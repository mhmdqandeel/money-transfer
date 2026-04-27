package com.progressoft.aiva.induction.money.transfer.presentation.cli.app;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ApplicationException;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.response.TransactionDto;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:19, Monday, 4/27/26**
 */
public class CLIApp {

    private final Scanner scanner;
    private final AccountUseCaseFactory accountUseCaseFactory;
    private final TransactionUseCaseFactory transactionUseCaseFactory;

    /**
     * Constructor that initializes the UI with use cases
     */
    public CLIApp(AccountUseCaseFactory accountUseCaseFactory,
                  TransactionUseCaseFactory transactionUseCaseFactory) {
        this.scanner = new Scanner(System.in);
        this.accountUseCaseFactory = accountUseCaseFactory;
        this.transactionUseCaseFactory = transactionUseCaseFactory;
    }

    /**
     * Start the main CLI loop
     */
    public void start() {
        while (true) {
            try {
                System.out.println("\nMoney Transfer CLI");
                System.out.println("1. List Accounts");
                System.out.println("2. List Transactions");
                System.out.println("3. Make Transaction");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> listAccounts();
                    case 2 -> listTransactions();
                    case 3 -> makeTransaction();
                    case 4 -> {
                        System.err.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (ApplicationException e) {
                System.err.println(e.getError().getCode() + ": " + e.getError().getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    /**
     * Display list of accounts
     */
    private void listAccounts() {
        List<AccountEntityDto> accounts = accountUseCaseFactory.listAccountUseCase().execute();
        System.out.println("\nAccounts:");
        if (accounts.isEmpty()) {
            System.err.println("No accounts found.");
        } else {
            for (AccountEntityDto account : accounts) {
                System.out.printf("Account Number: %s, Balance: %s %s%n",
                        account.accountNumber(), account.balance(), account.currency());
            }
        }
    }

    /**
     * Display transactions with pagination support
     */
    private void listTransactions() {
        System.out.println("Enter the desired page and size:");
        int page = scanner.nextInt();
        int size = scanner.nextInt();

        scanner.nextLine();

        // Ask if user wants to filter by date
        System.out.print("Do you want to filter transactions by date? (y/n): ");
        String filterByDate = scanner.nextLine().trim().toLowerCase();

        Instant from = Instant.MIN;
        Instant to = Instant.now();

        if ("y".equals(filterByDate) || "yes".equals(filterByDate)) {
            from = promptForDate("Enter start date (YYYY-MM-DD): ");
            to = promptForDate("Enter end date (YYYY-MM-DD): ");

            // Set end date to end of day
            to = to.atZone(java.time.ZoneId.systemDefault())
                    .toLocalDate()
                    .atTime(23, 59, 59)
                    .atZone(java.time.ZoneId.systemDefault())
                    .toInstant();
        }


        ListTransactionsRequest request = new ListTransactionsRequest(from, to);
        PageRequest<ListTransactionsRequest> pageRequest = new PageRequest<>(page, size, request);
        PageResponse<TransactionDto> response = transactionUseCaseFactory.listTransactionsUseCase().execute(pageRequest);

        if (response.content().isEmpty()) {
            System.err.println("No transactions found.");
            return;
        }

        System.out.println("\nTransactions (Page " + page + 1 + "):");
        for (TransactionDto txn : response.content()) {
            System.out.printf("UUID: %s, Account: %s, Amount: %s, Created: %s%n",
                    txn.uuid(), txn.debitAccountNo(), txn.amount(), txn.createdAt());
        }
    }

    /**
     * Helper method to prompt user for date input and convert to Instant
     */
    private Instant promptForDate(String prompt) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        while (true) {
            try {
                System.out.print(prompt);
                String dateInput = scanner.nextLine().trim();
                LocalDate localDate = LocalDate.parse(dateInput, formatter);
                return localDate.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant();
            } catch (DateTimeParseException e) {
                System.err.println("Invalid date format. Please use YYYY-MM-DD format.");
            }
        }
    }

    /**
     * Process a new transaction with user input
     */
    private void makeTransaction() {

        // Display beneficiary types and let user choose
        // TODO Optional make the Enum selection more dynamic using the values() and ordinal
        System.out.println("Select beneficiary type:");
        System.out.println("1. ALIAS");
        System.out.println("2. IBAN");
        System.out.println("3. MOBILE_NUMBER");
        System.out.print("Choose beneficiary type (1-3): ");

        int typeChoice = scanner.nextInt();
        scanner.nextLine();

        BeneficiaryType beneficiaryType = switch (typeChoice) {
            case 2 -> BeneficiaryType.IBAN;
            case 3 -> BeneficiaryType.MOBILE_NUMBER;
            default -> BeneficiaryType.ALIAS;
        };

        System.out.print("Enter beneficiary value: ");
        String beneficiary = scanner.nextLine();


        System.out.print("Enter debit account number: ");
        String debitAccount = scanner.nextLine();


        System.out.print("Enter amount: ");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine(); // consume newline

        String txnId = transactionUseCaseFactory.makeTransactionUseCase().execute(
                new MakeTransactionRequest(debitAccount, beneficiary, beneficiaryType, amount));
        System.out.println("Transaction created with ID: " + txnId);
    }

    public void close() {
        scanner.close();
    }
}
