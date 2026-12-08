package vn.practice.inventory.repository;
import vn.practice.inventory.entity.Product; import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product,Long> {}
