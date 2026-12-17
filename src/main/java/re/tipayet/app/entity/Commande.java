package re.tipayet.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "commandes")
@IdClass(CommandeId.class)
@Getter
@Setter
@NoArgsConstructor
public class Commande {

    @Column(name = "quantite")
    private Integer quantite;

    @Id
    @Column(name = "plat_idplat")
    private Integer platIdplat;

    @Id
    @Column(name = "client_idcli")
    private Integer clientIdcli;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_idcli", insertable = false, updatable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plat_idplat", insertable = false, updatable = false)
    private Plat plat;
}
