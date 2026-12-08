package vn.practice.product.repository;
import vn.practice.product.entity.ProductEntity; import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {}
