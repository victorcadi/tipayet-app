package re.tipayet.app.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import jakarta.servlet.MultipartConfigElement;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

/**
 * Expose les photos persistées hors du classpath comme ressources HTTP.
 *
 * <p>Le répertoire est configurable et les requêtes vers {@code /photos/**}
 * sont servies directement depuis ce stockage.</p>
 */
@Configuration
public class PhotoResourceConfig implements WebMvcConfigurer {
    private final String location;
    /**
     * Configure l'emplacement des ressources à partir du répertoire de photos.
     *
     * @param directory chemin configuré pour le stockage persistant des images
     */
    public PhotoResourceConfig(@Value("${TIPAYET_PHOTO_DIR:${tipayet.photo-dir:./storage/photos}}") String directory) {
        this.location=Path.of(directory).toAbsolutePath().normalize().toUri().toString();
    }
    /**
     * Définit les limites de téléversement HTTP alignées sur la taille des photos acceptées.
     *
     * @return configuration Servlet multipart
     */
    @Bean public MultipartConfigElement multipartConfigElement(){
        return new MultipartConfigElement("",5L*1024*1024,6L*1024*1024,0);
    }
    /**
     * Associe le chemin public des photos au répertoire persistant configuré.
     *
     * @param registry registre des gestionnaires de ressources MVC
     */
    @Override public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/photos/**").addResourceLocations(location).setCachePeriod(86400);
    }
}
