package najib.imane.najibimane.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import najib.imane.najibimane.enums.TypePai;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class paiement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date date;
    private double montant_pai;
    @Enumerated(EnumType.STRING)
    private TypePai typePai;

    @ManyToOne
    private ContratAss contratAss;

}
