package re.tipayet.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.OneToMany;

/**
 * Plat proposé dans le catalogue et administré par le gérant.
 *
 * <p>La visibilité client ({@code estactif}) est indépendante de la vente
 * ({@code estdispolible}) : un plat actif peut rester affiché comme épuisé.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC1–3, UC10, UC14–15 ; US01–03, US11–12,
 * US17–18 ; RG06–10, RG13–17 et critères R-01 à R-03, R-11 à R-18.</p>
 */
@Entity
@Table(name = "plat")
@Getter
@Setter
@NoArgsConstructor
public class Plat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idplat")
    private Integer idplat;

    @Column(name = "nom", length = 255)
    private String nom;

    @Column(name = "prix", precision = 10, scale = 2)
    private BigDecimal prix;

    @Column(name = "description")
    private String description;

    @Column(name = "photo", length = 255)
    private String photo;

    /** Indique si le plat peut être commandé ; ne détermine pas sa visibilité. */
    @Column(name = "estdispolible")
    private Boolean estdispolible;

    /** Indique si le plat apparaît dans le catalogue client. */
    @Column(name = "estactif")
    private Boolean estactif = true;

    /** Allergènes renseignés par le gérant et associés à ce plat. */
    @OneToMany(mappedBy = "plat", fetch = jakarta.persistence.FetchType.LAZY)
    private List<Allergene> allergenes = new ArrayList<>();
}
