//package com.example.rest_api_maven.api;
//
//import jakarta.persistence.EntityNotFoundException;
//import jakarta.persistence.OptimisticLockException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.ConstraintViolationException;
//import org.hibernate.StaleObjectStateException;
//import org.springframework.dao.DataIntegrityViolationException;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.http.converter.HttpMessageNotReadableException;
//import org.springframework.web.HttpRequestMethodNotSupportedException;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
//
//import java.util.NoSuchElementException;
//import java.util.stream.Collectors;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    private ResponseEntity<ErrorResponse> build(HttpStatus status, String message, HttpServletRequest req) {
//        return ResponseEntity.status(status)
//                .body(new ErrorResponse(status.value(), status.getReasonPhrase(), message, req.getRequestURI()));
//    }
//
//    @ExceptionHandler({
//            IllegalArgumentException.class,
//            HttpMessageNotReadableException.class,
//            MethodArgumentTypeMismatchException.class
//    })
//    public ResponseEntity<ErrorResponse> badRequest(Exception ex, HttpServletRequest req) {
//        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req);
//    }
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<ErrorResponse> validation(MethodArgumentNotValidException ex, HttpServletRequest req) {
//        String msg = ex.getBindingResult().getFieldErrors().stream()
//                .map(e -> e.getField() + " " + e.getDefaultMessage())
//                .collect(Collectors.joining("; "));
//        return build(HttpStatus.BAD_REQUEST, msg, req);
//    }
//
//    @ExceptionHandler(ConstraintViolationException.class)
//    public ResponseEntity<ErrorResponse> constraint(ConstraintViolationException ex, HttpServletRequest req) {
//        String msg = ex.getConstraintViolations().stream()
//                .map(v -> v.getPropertyPath() + " " + v.getMessage())
//                .collect(Collectors.joining("; "));
//        return build(HttpStatus.BAD_REQUEST, msg, req);
//    }
//
//    @ExceptionHandler({EntityNotFoundException.class, NoSuchElementException.class})
//    public ResponseEntity<ErrorResponse> notFound(RuntimeException ex, HttpServletRequest req) {
//        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req);
//    }
//
//    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
//    public ResponseEntity<ErrorResponse> methodNotAllowed(HttpRequestMethodNotSupportedException ex, HttpServletRequest req) {
//        return build(HttpStatus.METHOD_NOT_ALLOWED, ex.getMessage(), req);
//    }
//
//    @ExceptionHandler({OptimisticLockException.class, StaleObjectStateException.class})
//    public ResponseEntity<ErrorResponse> conflict(Exception ex, HttpServletRequest req) {
//        return build(HttpStatus.CONFLICT, ex.getMessage(), req);
//    }
//
//    @ExceptionHandler(DataIntegrityViolationException.class)
//    public ResponseEntity<ErrorResponse> dataIntegrity(DataIntegrityViolationException ex, HttpServletRequest req) {
//        return build(HttpStatus.CONFLICT, ex.getMostSpecificCause().getMessage(), req);
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> fallback(Exception ex, HttpServletRequest req) {
//        return build(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), req);
//    }
//}
