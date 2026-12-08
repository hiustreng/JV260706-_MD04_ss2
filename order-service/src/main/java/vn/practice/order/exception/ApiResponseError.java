package vn.practice.order.exception;
import java.time.Instant;
public record ApiResponseError(Instant timestamp, int status, String error, String message) {}
