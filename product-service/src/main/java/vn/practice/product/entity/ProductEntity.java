package vn.practice.product.entity;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="products")
public class ProductEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false, unique=true) private String sku;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal importPrice;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal sellPrice;
 @Column(nullable=false) private Integer stockQuantity;
 @Column(nullable=false) private Instant updatedAt=Instant.now();
 protected ProductEntity(){}
 public Long getId(){return id;} public String getName(){return name;} public String getSku(){return sku;} public BigDecimal getImportPrice(){return importPrice;} public BigDecimal getSellPrice(){return sellPrice;} public Integer getStockQuantity(){return stockQuantity;}
}
