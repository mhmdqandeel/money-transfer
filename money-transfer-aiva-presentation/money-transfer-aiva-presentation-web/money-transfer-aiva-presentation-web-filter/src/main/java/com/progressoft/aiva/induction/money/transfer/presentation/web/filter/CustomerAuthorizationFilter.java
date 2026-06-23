package com.progressoft.aiva.induction.money.transfer.presentation.web.filter;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ApplicationException;
import com.progressoft.aiva.induction.money.transfer.core.user.embeded.entity.UserType;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.UserTokenUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.user.token.factory.request.ValidateUserRoleRequest;
import com.progressoft.aiva.induction.money.transfer.presentation.web.exception.handler.ErrorResponse;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.LocalDateTime;


@RequiredArgsConstructor
public class CustomerAuthorizationFilter extends OncePerRequestFilter {

    private final UserTokenUseCaseFactory userTokenUseCaseFactory;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String method = request.getMethod();
        if (request.getRequestURI().startsWith("/api/v1/transactions/") && (method.equals("GET"))) {
            return true;
        }

        if (request.getRequestURI().startsWith("/api/v1/accounts") && (method.equals("GET"))) {
            return true;
        }

        if (request.getRequestURI().equals("/api/v1/users/login")) {
            return true;
        }

        return false;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || authHeader.isBlank()) {
            handleException(response, HttpStatus.UNAUTHORIZED, "Missing token");
            return;
        }

        String token = authHeader.replace("Bearer ", "").trim();

        try {
            userTokenUseCaseFactory.validateUserRoleUseCase().execute(
                    new ValidateUserRoleRequest(token, UserType.CUSTOMER)
            );
            filterChain.doFilter(request, response);

        } catch (ApplicationException exception) {
            handleException(response, HttpStatus.FORBIDDEN, exception.getError().getMessage());
        } catch (ServletException | IOException exception) {
            handleException(response, HttpStatus.UNAUTHORIZED, exception.getMessage());
            throw exception;
        }
    }

    private void handleException(
            HttpServletResponse response,
            HttpStatus status,
            String message
    ) throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                status.name(),
                message
        );

        ObjectMapper objectMapper = new ObjectMapper();
        response.sendError(status.value(), objectMapper.writeValueAsString(errorResponse));
    }
}
