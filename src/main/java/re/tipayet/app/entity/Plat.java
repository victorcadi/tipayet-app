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

    @Column(name = "estdispolible")
    private Boolean estdispolible;

    @Column(name = "estactif")
    private Boolean estactif;
}
