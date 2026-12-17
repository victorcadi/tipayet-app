package re.tipayet.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.beans.factory.annotation.Value;

/**
 * Configure l'authentification du gérant et la chaîne de sécurité HTTP.
 *
 * <p>Les identifiants sont fournis par la configuration active ; le mot de
 * passe est encodé en BCrypt avant d'être placé dans le service utilisateur.
 * Les routes du gérant nécessitent le rôle {@code GERANT}.</p>
 *
 * @see org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
 */
@Configuration
public class SecurityConfig {
    /** Crée l'encodeur BCrypt utilisé pour protéger le mot de passe gérant. */
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}

    /**
     * Construit le compte gérant uniquement lorsque ses identifiants sont configurés.
     *
     * @param encoder encodeur de mot de passe partagé par Spring Security
     * @param username identifiant fourni par la configuration ou l'environnement
     * @param password mot de passe fourni par la configuration ou l'environnement
     * @return service contenant le compte gérant configuré, éventuellement vide
     */
    @Bean UserDetailsService users(PasswordEncoder encoder,
                                   @Value("${tipayet.admin.username:${TIPAYET_ADMIN_USER:}}") String username,
                                   @Value("${tipayet.admin.password:${TIPAYET_ADMIN_PASSWORD:}}") String password){
        if(username.isBlank() || password.isBlank()) return new InMemoryUserDetailsManager();
        return new InMemoryUserDetailsManager(User.withUsername(username).password(encoder.encode(password)).roles("GERANT").build());
    }
    /**
     * Protège l'administration et active le formulaire de connexion et la déconnexion.
     *
     * @param http constructeur de la chaîne de filtres Spring Security
     * @return chaîne de sécurité HTTP de l'application
     * @throws Exception si la configuration de la chaîne échoue
     */
    @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(a->a.requestMatchers("/gerant/**").hasRole("GERANT").anyRequest().permitAll())
                .formLogin(f->f.defaultSuccessUrl("/gerant",true)).logout(l->l.logoutSuccessUrl("/" )).build();
    }
}
