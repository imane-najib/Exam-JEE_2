package najib.imane.najibimane.dtos;

import jakarta.persistence.*;
import lombok.Data;
import najib.imane.najibimane.entities.Client;
import najib.imane.najibimane.entities.paiement;
import najib.imane.najibimane.enums.NCouv;
import najib.imane.najibimane.enums.contratStatus;

import java.util.Date;
import java.util.List;

@Data
public class ContratSanteDTO extends ContratAssDTO{
    private String id;
    private Date dateSouscription;
    private Date dateValidation;
    private contratStatus status;
    private double montant_Cot;
    private  int dureeContrat;
    private double taux_couver;
    private ClientDTO clientDTO;
    private NCouv nCouv;
    private int nb_couv;
}
