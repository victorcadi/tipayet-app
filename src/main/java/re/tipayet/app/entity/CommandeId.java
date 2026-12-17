package re.tipayet.app.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

/** Composite identifier of {@link Commande}. */
@Getter
@Setter
@NoArgsConstructor
public class CommandeId implements Serializable {

    private Integer platIdplat;
    private Integer clientIdcli;

    public CommandeId(Integer platIdplat, Integer clientIdcli) {
        this.platIdplat = platIdplat;
        this.clientIdcli = clientIdcli;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommandeId)) {
            return false;
        }
        CommandeId that = (CommandeId) o;
        return Objects.equals(platIdplat, that.platIdplat)
            && Objects.equals(clientIdcli, that.clientIdcli);
    }

    @Override
    public int hashCode() {
        return Objects.hash(platIdplat, clientIdcli);
    }
}
