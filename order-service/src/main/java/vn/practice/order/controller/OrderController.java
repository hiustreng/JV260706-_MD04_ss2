package vn.practice.order.controller;
import vn.practice.order.dto.OrderResponseDTO;
import vn.practice.order.dto.OrderCreateRequest;
import vn.practice.order.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
@RestController @RequestMapping("/api/v1/orders")
public class OrderController {
 private final OrderService service;
 public OrderController(OrderService service){this.service=service;}
 @GetMapping("/health-check") public String healthCheck(){return service.healthCheck();}
 @GetMapping("/{id}") public OrderResponseDTO getById(@PathVariable Long id){return service.getById(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public OrderResponseDTO create(@Valid @RequestBody OrderCreateRequest request){return service.create(request);}
}
