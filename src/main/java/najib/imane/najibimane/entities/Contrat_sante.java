package najib.imane.najibimane.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import najib.imane.najibimane.enums.NCouv;

@Entity
@DiscriminatorValue("CS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contrat_sante extends ContratAss{
    private NCouv nCouv;
    private int nb_couv;
}
