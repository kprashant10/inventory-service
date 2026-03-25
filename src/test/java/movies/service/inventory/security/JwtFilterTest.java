package movies.service.inventory.security;

import io.jsonwebtoken.ExpiredJwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class JwtFilterTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void testValidToken_AllowsRequest() throws Exception {
        String token = "valid.jwt.token";
        String username = "testuser";

        when(jwtUtil.extract(token)).thenReturn(username);
        when(jwtUtil.isExpired(token)).thenReturn(false);

        String requestBody = "{\"showId\":\"123\",\"seats\":[\"A1\"],\"userId\":\"user1\"}";

        mockMvc.perform(post("/inventory/lock")
                        .header("Authorization", "Bearer " + token)
                        .contentType("application/json")
                        .content(requestBody))
                .andExpect(status().isOk());

        // Verify that extract was called with the token
        verify(jwtUtil).extract(token);
        verify(jwtUtil).isExpired(token);
    }

    @Test
    void testExpiredToken_Returns401Unauthorized() throws Exception {
        String token = "expired.jwt.token";

        when(jwtUtil.extract(token)).thenThrow(new ExpiredJwtException(null, null, "Token expired"));

        String requestBody = "{\"showId\":\"123\",\"seats\":[\"A1\"],\"userId\":\"user1\"}";

        mockMvc.perform(post("/inventory/lock")
                        .header("Authorization", "Bearer " + token)
                        .contentType("application/json")
                        .content(requestBody))
                .andExpect(status().isUnauthorized());

        verify(jwtUtil).extract(token);
    }

    @Test
    void testInvalidToken_Returns401Unauthorized() throws Exception {
        String token = "invalid.jwt.token";

        when(jwtUtil.extract(token)).thenThrow(new RuntimeException("Invalid token"));

        String requestBody = "{\"showId\":\"123\",\"seats\":[\"A1\"],\"userId\":\"user1\"}";

        mockMvc.perform(post("/inventory/lock")
                        .header("Authorization", "Bearer " + token)
                        .contentType("application/json")
                        .content(requestBody))
                .andExpect(status().isUnauthorized());

        verify(jwtUtil).extract(token);
    }

    @Test
    void testNoAuthorizationHeader_Returns403Forbidden() throws Exception {
        String requestBody = "{\"showId\":\"123\",\"seats\":[\"A1\"],\"userId\":\"user1\"}";

        mockMvc.perform(post("/inventory/lock")
                        .contentType("application/json")
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }

    @Test
    void testInvalidHeaderFormat_Returns403Forbidden() throws Exception {
        String requestBody = "{\"showId\":\"123\",\"seats\":[\"A1\"],\"userId\":\"user1\"}";

        mockMvc.perform(post("/inventory/lock")
                        .header("Authorization", "InvalidFormat token")
                        .contentType("application/json")
                        .content(requestBody))
                .andExpect(status().isForbidden());
    }
}
