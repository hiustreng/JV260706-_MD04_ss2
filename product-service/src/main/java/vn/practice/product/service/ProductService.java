package vn.practice.product.service;
import vn.practice.product.dto.ProductResponseDTO; import vn.practice.product.repository.ProductRepository; import org.springframework.stereotype.Service;
@Service public class ProductService {
 private final ProductRepository repository; public ProductService(ProductRepository repository){this.repository=repository;}
 public ProductResponseDTO getById(Long id){return repository.findById(id).map(p->new ProductResponseDTO(p.getId(),p.getName(),p.getSellPrice())).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND,"Không tìm thấy sản phẩm"));}
}
