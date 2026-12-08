package vn.practice.product.dto;
import java.math.BigDecimal;
public record ProductResponseDTO(Long id, String name, BigDecimal sellPrice) {}
