import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
public class AuthorizationControllerTest {

    @Autowired
    private AuthorizationController authorizationController;

    @Autowired
    private AuthorizationService authorizationService;

    @BeforeEach
    public void setUp() {
        // Setup for tests
    }

    @Test
    @WithMockUser(roles = {"ADMIN"})
    public void testAccessAdminEndpoint() {
        ResponseEntity<String> response = authorizationController.accessAdminEndpoint();
        assertEquals("Access to Admin Endpoint", response.getBody());
    }

    @Test
    @WithMockUser(roles = {"USER"})
    public void testAccessUserEndpoint() {
        ResponseEntity<String> response = authorizationController.accessUserEndpoint();
        assertEquals("Access to User Endpoint", response.getBody());
    }

    @Test
    @WithMockUser(roles = {"USER"})
    public void testDenyAccessToAdminEndpoint() {
        ResponseEntity<String> response = authorizationController.accessAdminEndpoint();
        assertEquals("Access Denied", response.getBody());
    }
}

package com.example.oa.system.authorization;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/authorization")
public class AuthorizationController {

    @Autowired
    private AuthorizationService authorizationService;

    /**
     * Access an admin-only endpoint.
     * @return ResponseEntity containing the access message
     */
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> accessAdminEndpoint() {
        return ResponseEntity.ok("Access to Admin Endpoint");
    }

    /**
     * Access a user-only endpoint.
     * @return ResponseEntity containing the access message
     */
    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<String> accessUserEndpoint() {
        return ResponseEntity.ok("Access to User Endpoint");
    }

    /**
     * Deny access to an endpoint if not authorized.
     * @return ResponseEntity containing the denial message
     */
    @GetMapping("/deny")
    public ResponseEntity<String> denyAccess() {
        return ResponseEntity.ok("Access Denied");
    }
}