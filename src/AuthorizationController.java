import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import com.example.oa.system.authorization.model.Role;
import com.example.oa.system.authorization.service.AuthorizationService;

@RestController
@RequestMapping("/api/authorization")
public class AuthorizationController {

    @Autowired
    private AuthorizationService authorizationService;

    /**
     * Assign a role to a user
     * @param userId the ID of the user
     * @param roleId the ID of the role
     * @return a response entity with status code
     */
    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/assignRole")
    public ResponseEntity<?> assignRoleToUser(@RequestParam Long userId, @RequestParam Long roleId) {
        try {
            authorizationService.assignRoleToUser(userId, roleId);
            return ResponseEntity.ok("Role assigned successfully");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error assigning role: " + e.getMessage());
        }
    }

    /**
     * Remove a role from a user
     * @param userId the ID of the user
     * @param roleId the ID of the role
     * @return a response entity with status code
     */
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/removeRole")
    public ResponseEntity<?> removeRoleFromUser(@RequestParam Long userId, @RequestParam Long roleId) {
        try {
            authorizationService.removeRoleFromUser(userId, roleId);
            return ResponseEntity.ok("Role removed successfully");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error removing role: " + e.getMessage());
        }
    }

    /**
     * Get roles of a user
     * @param userId the ID of the user
     * @return a response entity with roles or error message
     */
    @GetMapping("/userRoles")
    public ResponseEntity<?> getUserRoles(@RequestParam Long userId) {
        try {
            Role[] roles = authorizationService.getUserRoles(userId);
            return ResponseEntity.ok(roles);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error fetching user roles: " + e.getMessage());
        }
    }
}