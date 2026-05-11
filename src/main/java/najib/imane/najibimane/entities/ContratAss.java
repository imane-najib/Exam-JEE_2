package najib.imane.najibimane.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import najib.imane.najibimane.enums.contratStatus;

import java.util.Date;
import java.util.List;

@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type",length=4)
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class ContratAss {
    @Id
    private String id;
    private Date dateSouscription;
    private Date dateValidation;
    @Enumerated(EnumType.STRING)
    private contratStatus status;

    private double montant_Cot;
    private  int dureeContrat;
    private double taux_couver;
    @ManyToOne
    private Client client;
    @OneToMany(mappedBy = "contratAss",fetch = FetchType.LAZY)
    private List<paiement> paiements;
}