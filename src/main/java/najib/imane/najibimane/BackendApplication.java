package najib.imane.najibimane;

import najib.imane.najibimane.entities.*;
import najib.imane.najibimane.enums.NCouv;
import najib.imane.najibimane.enums.TypeLog;
import najib.imane.najibimane.enums.TypePai;
import najib.imane.najibimane.enums.contratStatus;
import najib.imane.najibimane.respositories.ClientRepository;
import najib.imane.najibimane.respositories.ContratAssRepository;
import najib.imane.najibimane.respositories.PaiementRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

    @Bean
    CommandLineRunner start (ClientRepository clientRepository,
                             ContratAssRepository contratAssRepository,
                             PaiementRepository paiementRepository) {
        return args -> {

            Stream.of("Hassan", "Yassine", "Aicha").forEach(name->{ // créer une liste des noms
                Client client =new Client();
                client.setName(name);
                client.setEmail(name+"@gmail.com");
                clientRepository.save(client);
            });

            clientRepository.findAll().forEach(cust->{
                Contrat_sante contratSante = new Contrat_sante();
                contratSante.setId (UUID.randomUUID().toString());
                contratSante.setDateSouscription(new Date());
                contratSante.setDateValidation (new Date());
                contratSante.setStatus (contratStatus.ENCOURS);
                contratSante.setMontant_Cot (Math.random()*90000);
                contratSante.setDureeContrat (12);
                contratSante.setClient(cust);
                contratSante.setNCouv(NCouv.BASIQUE);
                contratSante.setTaux_couver(6.6);
                contratSante.setNb_couv(9);
                contratAssRepository.save(contratSante);

                Contrat_habitation contratHabitation = new Contrat_habitation();
                contratHabitation.setId (UUID.randomUUID().toString());
                contratHabitation.setDateSouscription(new Date());
                contratHabitation.setDateValidation (new Date());
                contratHabitation.setStatus (contratStatus.ENCOURS);
                contratHabitation.setMontant_Cot (Math.random()*90000);
                contratHabitation.setDureeContrat (12);
                contratHabitation.setClient(cust);
                contratHabitation.setTypeLog(TypeLog.APPARTEMENT);
                contratHabitation.setTaux_couver(6.6);
                contratHabitation.setSuperficie(Math.random()*20000);
                contratHabitation.setAdresse("adresse");
                contratAssRepository.save(contratHabitation);

                Contrat_automobile contratAutomobile = new Contrat_automobile();
                contratAutomobile.setId (UUID.randomUUID().toString());
                contratAutomobile.setDateSouscription(new Date());
                contratAutomobile.setDateValidation (new Date());
                contratAutomobile.setStatus (contratStatus.ENCOURS);
                contratAutomobile.setMontant_Cot (Math.random()*90000);
                contratAutomobile.setDureeContrat (12);
                contratAutomobile.setClient(cust);
                contratAutomobile.setNumero_immatriculation("NM_Imm");
                contratAutomobile.setTaux_couver(6.6);
                contratAutomobile.setMarque("Marque");
                contratAutomobile.setModele("Modele");
                contratAssRepository.save(contratAutomobile);
            });

            contratAssRepository.findAll().forEach( cont->{
                for(int i=0; i<5; i++){
                    paiement pai = new paiement();
                    pai.setDate(new Date());
                    pai.setTypePai(TypePai.ANNUELLE);
                    pai.setMontant_pai(Math.random()*90000);
                    pai.setContratAss(cont);
                    paiementRepository.save(pai);
                }
            });

        };
    }

}
