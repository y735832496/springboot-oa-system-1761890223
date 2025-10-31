import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class AuthenticationServiceTest {

    @Autowired
    private AuthenticationService authenticationService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    public void setUp() {
        // Setup test data
        userRepository.save(new User("user1", passwordEncoder.encode("password1"), new Role("USER")));
    }

    @Test
    public void testAuthenticateUser() {
        String username = "user1";
        String password = "password1";
        assertTrue(authenticationService.authenticate(username, password));
    }

    @Test
    public void testAuthenticateInvalidUser() {
        String username = "invalidUser";
        String password = "invalidPassword";
        assertFalse(authenticationService.authenticate(username, password));
    }
}