package iq.adminassistant;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
public class HomeController {
  @GetMapping("/") public Map<String,Object> home() {
    return Map.of("app", "مساعد الادمن", "language", "Java / Spring Boot", "status", "starter-project", "notice", "هذا هيكل أولي؛ وظائف النظام الأصلية لم تُنقل كاملة بعد.");
  }
  @GetMapping("/health") public Map<String,String> health() { return Map.of("status", "ok"); }
}
