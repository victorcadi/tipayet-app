package re.tipayet.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Information d'allergène saisie par le gérant pour un plat.
 *
 * <p>L'allergène appartient à un seul {@link Plat}. L'application n'invente
 * pas de libellé et affiche uniquement les données enregistrées.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC13, US16 et critère R-16.</p>
 */
@Entity
@Table(name = "allergene")
@Getter
@Setter
@NoArgsConstructor
public class Allergene {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idall")
    private Integer idall;

    @Column(name = "code", length = 50)
    private String code;

    @Column(name = "libelle", length = 50)
    private String libelle;

    @Column(name = "description")
    private String description;

    /** Plat propriétaire ; chargé à la demande pour limiter les lectures inutiles. */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plat_idplat", nullable = false)
    private Plat plat;
}
