import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
public class AuthenticationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AuthenticationService authenticationService;

    @BeforeEach
    public void setUp() {
        // Setup necessary mock data or service initialization
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    public void testAuthenticate() throws Exception {
        // Mock the authentication service behavior
        given(authenticationService.authenticate("user", "password")).willReturn(ResponseEntity.ok("Authenticated"));

        mockMvc.perform(get("/authenticate")
                .param("username", "user")
                .param("password", "password"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", roles = {"USER"})
    public void testAuthenticateUnauthorized() throws Exception {
        mockMvc.perform(get("/authenticate")
                .param("username", "user")
                .param("password", "wrongPassword"))
                .andExpect(status().isUnauthorized());
    }
}