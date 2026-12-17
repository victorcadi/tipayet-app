package re.tipayet.app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class SecurityIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired UserDetailsService userDetailsService;
    @Autowired PasswordEncoder passwordEncoder;
    @Value("${tipayet.admin.username}") String adminUsername;
    @Value("${tipayet.admin.password}") String adminPassword;
    @Test void menuIsPublic() throws Exception {mvc.perform(get("/")).andExpect(status().isOk());}
    @Test void loginFormIsAvailable() throws Exception {mvc.perform(get("/login")).andExpect(status().isOk());}
    @Test void managerPagesRequireLogin() throws Exception {mvc.perform(get("/gerant/commandes")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/login"));}
    @Test @WithMockUser(roles="GERANT") void managerCanOpenOrders() throws Exception {mvc.perform(get("/gerant/commandes")).andExpect(status().isOk());}
    @Test @WithMockUser(roles="GERANT") void managerFormRendersCsrfToken() throws Exception {mvc.perform(get("/gerant/plats/nouveau")).andExpect(status().isOk()).andExpect(content().string(org.hamcrest.Matchers.containsString("name=\"_csrf\"")));}
    @Test @WithMockUser(roles="GERANT") void managerPostRequiresCsrf() throws Exception {mvc.perform(post("/gerant/commandes/999/prete")).andExpect(status().isForbidden());}
    @Test void testCredentialsAuthenticateUsingEncodedPassword() throws Exception {
        var stored=userDetailsService.loadUserByUsername(adminUsername);
        org.junit.jupiter.api.Assertions.assertNotEquals(adminPassword,stored.getPassword());
        org.junit.jupiter.api.Assertions.assertTrue(passwordEncoder.matches(adminPassword,stored.getPassword()));
        var result=mvc.perform(post("/login").param("username",adminUsername).param("password",adminPassword).with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/gerant")).andReturn();
        var session=(MockHttpSession)result.getRequest().getSession(false);
        mvc.perform(get("/gerant/commandes").session(session)).andExpect(status().isOk());
    }
}
