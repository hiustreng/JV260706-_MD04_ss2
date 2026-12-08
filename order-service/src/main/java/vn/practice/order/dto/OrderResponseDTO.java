package vn.practice.order.dto;
import java.math.BigDecimal;
public record OrderResponseDTO(Long id, String customerName, BigDecimal totalAmount) {}
