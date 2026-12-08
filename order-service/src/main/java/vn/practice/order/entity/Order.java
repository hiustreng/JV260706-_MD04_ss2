package vn.practice.order.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
@Entity @Table(name="orders")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String customerName;
 @Column(nullable=false, precision=12, scale=2) private BigDecimal totalAmount;
 public Order(String customerName, BigDecimal totalAmount) { this.customerName=customerName; this.totalAmount=totalAmount; }
}
