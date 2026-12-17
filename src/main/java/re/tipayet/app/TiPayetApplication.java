package re.tipayet.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de l'application web TiPayet.
 *
 * <p>Active l'auto-configuration Spring Boot et le balayage des composants
 * contenus dans {@code re.tipayet.app}.</p>
 */
@SpringBootApplication
public class TiPayetApplication {

	/**
	 * Démarre le contexte Spring et le serveur web embarqué.
	 *
	 * @param args arguments transmis au lancement de l'application
	 */
	public static void main(String[] args) {
		SpringApplication.run(TiPayetApplication.class, args);
	}

}
