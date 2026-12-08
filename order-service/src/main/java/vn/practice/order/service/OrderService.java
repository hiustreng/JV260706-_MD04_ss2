package vn.practice.order.service;
import vn.practice.order.dto.OrderResponseDTO;
import vn.practice.order.dto.OrderCreateRequest;
import vn.practice.order.entity.Order;
import vn.practice.order.exception.ResourceNotFoundException;
import vn.practice.order.repository.OrderRepository;
import org.springframework.stereotype.Service;
@Service
public class OrderService {
 private final OrderRepository repository;
 public OrderService(OrderRepository repository){this.repository=repository;}
 public String healthCheck(){return "Order Service is Up";}
 public OrderResponseDTO getById(Long id){ Order order=repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Order với ID "+id+" không tồn tại trên hệ thống!")); return toDto(order); }
 public OrderResponseDTO create(OrderCreateRequest request){return toDto(repository.save(new Order(request.customerName(),request.totalAmount())));}
 private OrderResponseDTO toDto(Order o){return new OrderResponseDTO(o.getId(),o.getCustomerName(),o.getTotalAmount());}
}
