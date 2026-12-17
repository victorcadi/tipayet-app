package re.tipayet.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Coordonnées nécessaires pour contacter le client au sujet d'une commande.
 *
 * <p>Aucun compte client n'est créé ; le client est associé à ses commandes
 * par la relation définie dans {@link Commande}.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC6, US06 et critère R-07.</p>
 */
@Entity
@Table(name = "client")
@Getter
@Setter
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcli")
    private Integer idcli;

    @Column(name = "nom", length = 50)
    private String nom;

    @Column(name = "prenom", length = 50)
    private String prenom;

    @Column(name = "telephone", length = 50)
    private String telephone;

    /** Commandes rattachées à ce client, sans cascade de suppression. */
    @OneToMany(mappedBy = "client")
    private List<Commande> commandes = new ArrayList<>();
}
