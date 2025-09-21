package lk.ijse.back_end.exception;

import io.jsonwebtoken.ExpiredJwtException;
import lk.ijse.back_end.dto.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UsernameNotFoundException.class)
    public APIResponse handleUserNameNotFoundException(UsernameNotFoundException ex) {
        return new APIResponse(404, "User not found", null);
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public APIResponse handleBadCredentialsException(BadCredentialsException ex) {
        return new APIResponse(401, "Invalid credentials", null);
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public APIResponse handleException(ExpiredJwtException ex) {
        return new APIResponse(401, "JWT Token Expired ", null);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public APIResponse handleException(Exception ex) {
        return new APIResponse(500, "Internal Server Error: " + ex.getMessage(), null);
    }
}
