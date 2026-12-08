package vn.practice.inventory.entity;
import jakarta.persistence.*;
@Entity @Table(name="products") public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private Integer quantity;
 protected Product(){} public Long getId(){return id;} public String getName(){return name;} public Integer getQuantity(){return quantity;}
}
