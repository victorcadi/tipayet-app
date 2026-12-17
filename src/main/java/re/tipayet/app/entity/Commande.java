package re.tipayet.app.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Commande validée par un client et traitée par le gérant.
 *
 * <p>La référence est unique ; les lignes sont persistées en cascade avec la
 * commande afin de conserver le récapitulatif commandé.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC5, UC8–9, UC16 ; US08–09, US19 ; RG24–28,
 * RG30 et critères R-08, R-09 et R-19.</p>
 */
@Entity
@Table(name = "commandes")
@Getter
@Setter
@NoArgsConstructor
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcommande")
    private Integer idcommande;

    /** Référence publique unique permettant de retrouver la commande. */
    @Column(name = "reference", nullable = false, unique = true, length = 30)
    private String reference;

    @Column(name = "date_creation", nullable = false)
    private LocalDateTime dateCreation;

    @Column(name = "statut", nullable = false, length = 30)
    private String statut;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_idcli", nullable = false)
    private Client client;

    /** Lignes appartenant à la commande et persistées avec celle-ci. */
    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneCommande> lignes = new ArrayList<>();
}
