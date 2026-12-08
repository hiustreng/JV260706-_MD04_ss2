package vn.practice.order.dto;
import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Digits;
public record OrderCreateRequest(
 @NotBlank(message="Tên khách hàng không được để trống") String customerName,
 @NotNull(message="Tổng tiền là bắt buộc")
 @PositiveOrZero(message="Tổng tiền phải lớn hơn hoặc bằng 0")
 @Digits(integer=10, fraction=2, message="Tổng tiền tối đa 10 chữ số nguyên và 2 chữ số thập phân")
 BigDecimal totalAmount
) {}
