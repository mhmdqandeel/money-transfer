//package com.progressoft.aiva.induction.money.transfer.presentation.web.e2e.test;
//
//import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.MakeTransactionRequest;
//import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.RevertTransactionRequest;
//import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
//import com.progressoft.aiva.induction.money.transfer.presentation.web.context.spring.Main;
//import com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller.response.MakeTransactionResponse;
//import com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller.response.RevertTransactionResponse;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
//import tools.jackson.databind.ObjectMapper;
//
//import java.math.BigDecimal;
//import java.time.Instant;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest(classes = Main.class)
//@AutoConfigureMockMvc
//@ActiveProfiles("test")
//class TransactionE2ETest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    private static final String BASE_URL = "/api/v1/transactions";
//
//    @Nested
//    @DisplayName("POST /api/v1/transactions - Make Transaction Tests")
//    class MakeTransactionTests {
//
//        @Test
////        @DisplayName("Should create a transaction successfully")
//        void testMakeTransactionSuccess() throws Exception {
//            // Arrange
//            MakeTransactionRequest request = new MakeTransactionRequest(
//                    "1234",
//                    "MHMD15E",
//                    "ALIAS",
//                    new BigDecimal("100.00")
//            );
//
//            // Act & Assert
//            MvcResult result = mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andDo(print())
//                    .andExpect(status().isCreated())
//                    .andReturn();
//
//            MakeTransactionResponse response = objectMapper.readValue(
//                    result.getResponse().getContentAsString(),
//                    MakeTransactionResponse.class
//            );
//
//            assertNotNull(response);
//            assertNotNull(response.transactionUuid());
//            assertFalse(response.transactionUuid().isBlank());
//        }
//
//        @Test
//        @DisplayName("Should fail when debit account number is blank")
//        void testMakeTransactionWithBlankAccountNumber() throws Exception {
//            // Arrange
//            MakeTransactionRequest request = new MakeTransactionRequest(
//                    "",
//                    "Ali Ahmed",
//                    "MOBILE_NUMBER",
//                    new BigDecimal("100.00")
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when debit account number contains non-digits")
//        void testMakeTransactionWithInvalidAccountNumber() throws Exception {
//            // Arrange
//            MakeTransactionRequest request = new MakeTransactionRequest(
//                    "ABC123",
//                    "Ali Ahmed",
//                    "MOBILE_NUMBER",
//                    new BigDecimal("100.00")
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when beneficiary value is null")
//        void testMakeTransactionWithNullBeneficiary() throws Exception {
//            // Arrange
//            String requestBody = "{\"debitAccountNo\": \"1001\", \"beneficiaryValue\": null, \"beneficiaryType\": \"MOBILE_NUMBER\", \"amount\": 100.00}";
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(requestBody))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when beneficiary type is invalid")
//        void testMakeTransactionWithInvalidBeneficiaryType() throws Exception {
//            // Arrange
//            String requestBody = "{\"debitAccountNo\": \"1001\", \"beneficiaryValue\": \"Ali Ahmed\", \"beneficiaryType\": \"INVALID_TYPE\", \"amount\": 100.00}";
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(requestBody))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when amount is zero or negative")
//        void testMakeTransactionWithInvalidAmount() throws Exception {
//            // Arrange
//            MakeTransactionRequest request = new MakeTransactionRequest(
//                    "1001",
//                    "Ali Ahmed",
//                    "MOBILE_NUMBER",
//                    new BigDecimal("0.00")
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when amount is negative")
//        void testMakeTransactionWithNegativeAmount() throws Exception {
//            // Arrange
//            MakeTransactionRequest request = new MakeTransactionRequest(
//                    "1001",
//                    "Ali Ahmed",
//                    "MOBILE_NUMBER",
//                    new BigDecimal("-50.00")
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should succeed with IBAN beneficiary type")
//        void testMakeTransactionWithIbanType() throws Exception {
//            // Arrange
//            MakeTransactionRequest request = new MakeTransactionRequest(
//                    "1234",
//                    "JO94CBJO0010000000000131000302",
//                    "IBAN",
//                    new BigDecimal("250.50")
//            );
//
//            // Act & Assert
//            MvcResult result = mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isCreated())
//                    .andReturn();
//
//            MakeTransactionResponse response = objectMapper.readValue(
//                    result.getResponse().getContentAsString(),
//                    MakeTransactionResponse.class
//            );
//
//            assertNotNull(response.transactionUuid());
//        }
//    }
//
//    @Nested
//    @DisplayName("GET /api/v1/transactions - List Transactions Tests")
//    class ListTransactionsTests {
//
//        @Test
//        @DisplayName("Should list transactions with default pagination")
//        void testListTransactionsWithDefaultPagination() throws Exception {
//            // Arrange
//            Instant now = Instant.now();
//
//            // Act & Assert
//            MvcResult result = mockMvc.perform(get(BASE_URL + "/")
//                            .param("size", "10")
//                            .param("page", "0")
//                            .param("createdFrom", now.minus(java.time.Duration.ofDays(30)).toString())
//                            .param("createdTo", now.toString()))
//                    .andExpect(status().isOk())
//                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                    .andReturn();
//
//            PageResponse<?> response = objectMapper.readValue(
//                    result.getResponse().getContentAsString(),
//                    PageResponse.class
//            );
//
//            assertNotNull(response);
//            assertEquals(0, response.page());
//            assertEquals(10, response.size());
//        }
//
//        @Test
//        @DisplayName("Should list transactions with custom page size")
//        void testListTransactionsWithCustomPageSize() throws Exception {
//            // Arrange
//            Instant now = Instant.now();
//
//            // Act & Assert
//            MvcResult result = mockMvc.perform(get(BASE_URL + "/")
//                            .param("size", "25")
//                            .param("page", "0")
//                            .param("createdFrom", now.minus(java.time.Duration.ofDays(30)).toString())
//                            .param("createdTo", now.toString()))
//                    .andExpect(status().isOk())
//                    .andReturn();
//
//            PageResponse<?> response = objectMapper.readValue(
//                    result.getResponse().getContentAsString(),
//                    PageResponse.class
//            );
//
//            assertEquals(25, response.size());
//        }
//
//        @Test
//        @DisplayName("Should list transactions with specific page")
//        void testListTransactionsWithSpecificPage() throws Exception {
//            // Arrange
//            Instant now = Instant.now();
//
//            // Act & Assert
//            MvcResult result = mockMvc.perform(get(BASE_URL + "/")
//                            .param("size", "10")
//                            .param("page", "2")
//                            .param("createdFrom", now.minus(java.time.Duration.ofDays(30)).toString())
//                            .param("createdTo", now.toString()))
//                    .andExpect(status().isOk())
//                    .andReturn();
//
//            PageResponse<?> response = objectMapper.readValue(
//                    result.getResponse().getContentAsString(),
//                    PageResponse.class
//            );
//
//            assertEquals(2, response.page());
//        }
//
//        @Test
//        @DisplayName("Should return empty list with date range that has no transactions")
//        void testListTransactionsWithNoResultsInDateRange() throws Exception {
//            // Arrange
//            Instant pastDate = Instant.parse("2020-01-01T00:00:00Z");
//            Instant earlierDate = Instant.parse("2020-01-02T00:00:00Z");
//
//            // Act & Assert
//            MvcResult result = mockMvc.perform(get(BASE_URL + "/")
//                            .param("size", "10")
//                            .param("page", "0")
//                            .param("createdFrom", pastDate.toString())
//                            .param("createdTo", earlierDate.toString()))
//                    .andExpect(status().isOk())
//                    .andReturn();
//
//            PageResponse<?> response = objectMapper.readValue(
//                    result.getResponse().getContentAsString(),
//                    PageResponse.class
//            );
//
//            assertNotNull(response);
//            assertEquals(0, response.totalElements());
//        }
//
//        @Test
//        @DisplayName("Should have correct response structure")
//        void testListTransactionsResponseStructure() throws Exception {
//            // Arrange
//            Instant now = Instant.now();
//
//            // Act & Assert
//            MvcResult result = mockMvc.perform(get(BASE_URL + "/")
//                            .param("size", "10")
//                            .param("page", "0")
//                            .param("createdFrom", now.minus(java.time.Duration.ofDays(30)).toString())
//                            .param("createdTo", now.toString()))
//                    .andExpect(status().isOk())
//                    .andReturn();
//
//            PageResponse<?> response = objectMapper.readValue(
//                    result.getResponse().getContentAsString(),
//                    PageResponse.class
//            );
//
//            assertNotNull(response.content());
//            assertTrue(response.page() >= 0);
//            assertTrue(response.size() > 0);
//            assertTrue(response.totalElements() >= 0);
//            assertTrue(response.totalPages() >= 0);
//        }
//    }
//
//    @Nested
//    @DisplayName("POST /api/v1/transactions/revert - Revert Transaction Tests")
//    class RevertTransactionTests {
//
//        @Test
//        @DisplayName("Should revert an existing transaction")
//        void testRevertTransactionSuccess() throws Exception {
//            // Arrange - First create a transaction
//            MakeTransactionRequest makeRequest = new MakeTransactionRequest(
//                    "666",
//                    "MHMD127",
//                    "ALIAS",
//                    new BigDecimal("100.00")
//            );
//
//            MvcResult createResult = mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(makeRequest)))
//                    .andExpect(status().isCreated())
//                    .andReturn();
//
//            MakeTransactionResponse createResponse = objectMapper.readValue(
//                    createResult.getResponse().getContentAsString(),
//                    MakeTransactionResponse.class
//            );
//
//            String transactionUuid = createResponse.transactionUuid();
//
//            // Now revert the transaction
//            RevertTransactionRequest revertRequest = new RevertTransactionRequest(
//                    transactionUuid,
//                    "Customer requested reversal"
//            );
//
//            // Act & Assert
//            MvcResult revertResult = mockMvc.perform(post(BASE_URL + "/revert")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(revertRequest)))
//                    .andExpect(status().isOk())
//                    .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                    .andReturn();
//
//            RevertTransactionResponse revertResponse = objectMapper.readValue(
//                    revertResult.getResponse().getContentAsString(),
//                    RevertTransactionResponse.class
//            );
//
//            assertNotNull(revertResponse);
//            assertNotNull(revertResponse.revertTransactionId());
//            assertFalse(revertResponse.revertTransactionId().isBlank());
//        }
//
//        @Test
//        @DisplayName("Should fail when transaction UUID is blank")
//        void testRevertTransactionWithBlankUuid() throws Exception {
//            // Arrange
//            RevertTransactionRequest request = new RevertTransactionRequest(
//                    "",
//                    "Customer requested reversal"
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/revert")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when reason is blank")
//        void testRevertTransactionWithBlankReason() throws Exception {
//            // Arrange
//            RevertTransactionRequest request = new RevertTransactionRequest(
//                    "550e8400-e29b-41d4-a716-446655440000",
//                    ""
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/revert")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when reason is too short")
//        void testRevertTransactionWithShortReason() throws Exception {
//            // Arrange
//            RevertTransactionRequest request = new RevertTransactionRequest(
//                    "550e8400-e29b-41d4-a716-446655440000",
//                    "ab"
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/revert")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//        @Test
//        @DisplayName("Should fail when reason is too long")
//        void testRevertTransactionWithLongReason() throws Exception {
//            // Arrange
//            String longReason = "a".repeat(256); // More than 255 characters
//            RevertTransactionRequest request = new RevertTransactionRequest(
//                    "550e8400-e29b-41d4-a716-446655440000",
//                    longReason
//            );
//
//            // Act & Assert
//            mockMvc.perform(post(BASE_URL + "/revert")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(request)))
//                    .andExpect(status().isBadRequest());
//        }
//
//    }
//
//    @Nested
//    @DisplayName("Transaction Controller Integration Tests")
//    class IntegrationTests {
//
//        @Test
//        @DisplayName("Should create a transaction and then revert it successfully")
//        void testCreateAndRevertTransactionFlow() throws Exception {
//            // Step 1: Create a transaction
//            MakeTransactionRequest makeRequest = new MakeTransactionRequest(
//                    "1234",
//                    "MHMD127",
//                    "ALIAS",
//                    new BigDecimal("150.00")
//            );
//
//            MvcResult createResult = mockMvc.perform(post(BASE_URL + "/")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(makeRequest)))
//                    .andExpect(status().isCreated())
//                    .andReturn();
//
//            MakeTransactionResponse createResponse = objectMapper.readValue(
//                    createResult.getResponse().getContentAsString(),
//                    MakeTransactionResponse.class
//            );
//
//            String transactionUuid = createResponse.transactionUuid();
//            assertNotNull(transactionUuid);
//
//            // Step 2: Verify transaction exists in the list
//            Instant now = Instant.now();
//            MvcResult listResult = mockMvc.perform(get(BASE_URL + "/")
//                            .param("size", "10")
//                            .param("page", "0")
//                            .param("createdFrom", now.minus(java.time.Duration.ofMinutes(1)).toString())
//                            .param("createdTo", now.toString()))
//                    .andExpect(status().isOk())
//                    .andReturn();
//
//            PageResponse<?> listResponse = objectMapper.readValue(
//                    listResult.getResponse().getContentAsString(),
//                    PageResponse.class
//            );
//
//            assertTrue(listResponse.totalElements() > 0);
//
//            // Step 3: Revert the transaction
//            RevertTransactionRequest revertRequest = new RevertTransactionRequest(
//                    transactionUuid,
//                    "Integration test reversal"
//            );
//
//            MvcResult revertResult = mockMvc.perform(post(BASE_URL + "/revert")
//                            .contentType(MediaType.APPLICATION_JSON)
//                            .content(objectMapper.writeValueAsString(revertRequest)))
//                    .andExpect(status().isOk())
//                    .andReturn();
//
//            RevertTransactionResponse revertResponse = objectMapper.readValue(
//                    revertResult.getResponse().getContentAsString(),
//                    RevertTransactionResponse.class
//            );
//
//            assertNotNull(revertResponse.revertTransactionId());
//        }
//    }
//}
