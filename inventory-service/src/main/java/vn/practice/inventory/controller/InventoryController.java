package vn.practice.inventory.controller;
import vn.practice.inventory.entity.Product; import vn.practice.inventory.repository.ProductRepository; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/v1/inventory/products") public class InventoryController {
 private final ProductRepository repository; public InventoryController(ProductRepository repository){this.repository=repository;}
 @GetMapping public List<Product> all(){return repository.findAll();}
 @GetMapping("/health-check") public String health(){return "Inventory Service is Up";}
}
