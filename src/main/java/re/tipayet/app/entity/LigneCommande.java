package re.tipayet.app.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

/**
 * Ligne d'une commande avec les données du plat au moment de l'achat.
 *
 * <p>Le nom et le prix unitaire sont des instantanés : les modifications
 * ultérieures de la fiche plat ne changent pas le récapitulatif historique.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC5, UC8 et critère R-08.</p>
 */
@Entity
@Table(name = "ligne_commande")
@Getter
@Setter
@NoArgsConstructor
public class LigneCommande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idligne")
    private Integer idligne;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "commande_idcommande", nullable = false)
    private Commande commande;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plat_idplat", nullable = false)
    private Plat plat;

    @Column(name = "quantite", nullable = false)
    private Integer quantite;

    /** Nom historique du plat, conservé même si sa fiche évolue. */
    @Column(name = "nom_plat", nullable = false, length = 255)
    private String nomPlat;

    /** Prix historique unitaire, enregistré en décimal exact. */
    @Column(name = "prix_unitaire", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixUnitaire;

    /**
     * Calcule le sous-total à partir du prix historique et de la quantité.
     *
     * @return prix unitaire multiplié par la quantité, ou zéro si une valeur manque
     */
    @jakarta.persistence.Transient
    public BigDecimal getSousTotal() {
        return prixUnitaire == null || quantite == null ? BigDecimal.ZERO : prixUnitaire.multiply(BigDecimal.valueOf(quantite));
    }
}
