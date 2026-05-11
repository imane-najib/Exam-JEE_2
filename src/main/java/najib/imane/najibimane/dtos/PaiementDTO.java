package najib.imane.najibimane.dtos;

import lombok.Data;
import najib.imane.najibimane.enums.TypePai;

import java.util.Date;
@Data
public class PaiementDTO {
    private Long id;
    private Date date;
    private double montant_pai;
    private TypePai typePai;
    private ContratAssDTO contratAssDTO;
}
