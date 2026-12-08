package vn.practice.user.controller;
import vn.practice.user.repository.UserRepository; import vn.practice.user.entity.User; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/v1/users") public class UserController {
 private final UserRepository repository; public UserController(UserRepository repository){this.repository=repository;}
 @GetMapping public List<User> all(){return repository.findAll();}
 @GetMapping("/health-check") public String health(){return "User Service is Up";}
}
