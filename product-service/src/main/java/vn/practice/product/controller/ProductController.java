package vn.practice.product.controller;
import vn.practice.product.dto.ProductResponseDTO; import vn.practice.product.service.ProductService; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/products") public class ProductController {
 private final ProductService service; public ProductController(ProductService service){this.service=service;}
 @GetMapping("/{id}") public ProductResponseDTO getById(@PathVariable Long id){return service.getById(id);}
}
