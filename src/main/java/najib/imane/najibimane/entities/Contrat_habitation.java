package najib.imane.najibimane.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import najib.imane.najibimane.enums.TypeLog;

@Entity
@DiscriminatorValue("CH")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contrat_habitation extends ContratAss {
    private TypeLog typeLog;
    private String adresse;
    private double superficie;
}
