package najib.imane.najibimane.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("CA")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contrat_automobile extends ContratAss{
    private String numero_immatriculation;
    private String marque;
    private String modele;
}
