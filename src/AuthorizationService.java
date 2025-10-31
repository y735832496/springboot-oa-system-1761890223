import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthorizationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    /**
     * Checks if the current user has a specific role.
     *
     * @param role the role to check
     * @return true if the user has the role, false otherwise
     */
    @Transactional(readOnly = true)
    public boolean hasRole(String role) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals(role));
    }

    /**
     * Finds the current user's ID based on the authentication context.
     *
     * @return the user's ID
     */
    @Transactional(readOnly = true)
    public Optional<Long> getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return Optional.empty();
        }
        return userRepository.findByUsername(authentication.getName()).map(User::getId);
    }

    /**
     * Checks if the current user is authorized to perform an action based on role.
     *
     * @param role the required role
     * @throws AuthorizationException if the user is not authorized
     */
    @Transactional(readOnly = true)
    public void checkAuthorization(String role) throws AuthorizationException {
        if (!hasRole(role)) {
            throw new AuthorizationException("User is not authorized to perform this action.");
        }
    }
}

class AuthorizationException extends RuntimeException {
    public AuthorizationException(String message) {
        super(message);
    }
}