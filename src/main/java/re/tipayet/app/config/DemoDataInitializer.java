package re.tipayet.app.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import re.tipayet.app.entity.Plat;
import re.tipayet.app.repository.PlatRepository;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Insère des plats de démonstration manquants au démarrage du profil dev.
 *
 * <p>L'initialisation est idempotente par nom et n'est pas activée en
 * production ; les prix et descriptions créés sont explicitement des données
 * fictives de démonstration.</p>
 */
@Component
@Profile("dev & !prod")
public class DemoDataInitializer implements ApplicationRunner {
    private static final List<DemoDish> DEMO_DISHES = List.of(
            new DemoDish("TEST — Démo cari végétarien", "2.50", true),
            new DemoDish("TEST — Démo bol de riz", "3.75", true),
            new DemoDish("TEST — Démo gâteau de patate douce", "1.25", false)
    );

    private final PlatRepository plats;

    /**
     * Crée l'initialiseur avec le dépôt des plats.
     *
     * @param plats dépôt utilisé pour détecter et insérer les plats de démo
     */
    public DemoDataInitializer(PlatRepository plats) {
        this.plats = plats;
    }

    /**
     * Ajoute uniquement les plats de démonstration dont le nom est absent.
     *
     * @param args arguments du lancement Spring Boot
     */
    @Override
    public void run(ApplicationArguments args) {
        Set<String> names = new HashSet<>(plats.findAllByOrderByNomAsc().stream().map(Plat::getNom).toList());
        for (DemoDish demo : DEMO_DISHES) {
            if (names.add(demo.name())) {
                Plat plat = new Plat();
                plat.setNom(demo.name());
                plat.setPrix(new BigDecimal(demo.price()));
                plat.setDescription("Donnée de démonstration — prix fictif de test.");
                plat.setEstdispolible(demo.available());
                plat.setEstactif(true);
                plats.save(plat);
            }
        }
    }

    /** Valeurs de départ d'un plat de démonstration, sans allergène fictif. */
    private record DemoDish(String name, String price, boolean available) { }
}
