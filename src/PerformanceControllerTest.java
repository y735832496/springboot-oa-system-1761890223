import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        return ResponseEntity.ok(employeeService.save(employee));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employee) {
        return ResponseEntity.ok(employeeService.update(id, employee));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.ok().build();
    }
}

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

    @Autowired
    private PerformanceService performanceService;

    @PostMapping("/score")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<PerformanceScore> scorePerformance(@Valid @RequestBody PerformanceScoreRequest request) {
        return ResponseEntity.ok(performanceService.scorePerformance(request));
    }
}

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest request) {
        String token = authenticationService.login(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(token);
    }
}

@RestController
@RequestMapping("/api/role")
public class AuthorizationController {

    @Autowired
    private AuthorizationService authorizationService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(authorizationService.findAllRoles());
    }
}

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Employee findById(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee update(Long id, Employee employee) {
        return employeeRepository.findById(id).map(existingEmployee -> {
            existingEmployee.setName(employee.getName());
            existingEmployee.setPosition(employee.getPosition());
            return employeeRepository.save(existingEmployee);
        }).orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }
}

@Service
public class PerformanceService {

    public PerformanceScore scorePerformance(PerformanceScoreRequest request) {
        // Logic to calculate performance score
        return new PerformanceScore();
    }
}

@Service
public class AuthenticationService {

    public String login(String username, String password) {
        // Logic to authenticate and generate token
        return "token";
    }
}

@Service
public class AuthorizationService {

    public List<Role> findAllRoles() {
        // Logic to fetch roles
        return List.of(new Role());
    }
}

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Long> {
}

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String position;
    // Getters and Setters
}

@Entity
public class Performance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // Performance attributes
    // Getters and Setters
}

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    // Getters and Setters
}

@Entity
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    // Getters and Setters
}

class PerformanceScoreRequest {
    // Request attributes for performance scoring
    // Getters and Setters
}

class PerformanceScore {
    // Performance score attributes
    // Getters and Setters
}