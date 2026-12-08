package vn.practice.order.exception;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.stream.Collectors;
import org.springframework.web.bind.MethodArgumentNotValidException;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 public ResponseEntity<ApiResponseError> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
  return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponseError(Instant.now(),404,"Not Found",ex.getMessage()));
 }
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<ApiResponseError> handleValidation(MethodArgumentNotValidException ex) {
  String message=ex.getBindingResult().getFieldErrors().stream().map(error->error.getDefaultMessage()).collect(Collectors.joining("; "));
  return ResponseEntity.badRequest().body(new ApiResponseError(Instant.now(),400,"Bad Request",message));
 }
 @ExceptionHandler(Exception.class)
 public ResponseEntity<ApiResponseError> handleUnexpected(Exception ex) {
  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponseError(Instant.now(),500,"Internal Server Error","Đã xảy ra lỗi nội bộ."));
 }
}
