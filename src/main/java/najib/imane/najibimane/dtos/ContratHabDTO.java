package najib.imane.najibimane.dtos;

import lombok.Data;
import najib.imane.najibimane.enums.TypeLog;
import najib.imane.najibimane.enums.contratStatus;

import java.util.Date;

@Data
public class ContratHabDTO extends ContratAssDTO{
    private String id;
    private Date dateSouscription;
    private Date dateValidation;
    private contratStatus status;
    private double montant_Cot;
    private  int dureeContrat;
    private double taux_couver;
    private ClientDTO clientDTO;
    private TypeLog typeLog;
    private String adresse;
    private double superficie;
}
