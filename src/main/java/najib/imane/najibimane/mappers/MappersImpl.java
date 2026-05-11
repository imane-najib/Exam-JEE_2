package najib.imane.najibimane.mappers;


import najib.imane.najibimane.dtos.*;
import najib.imane.najibimane.entities.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class MappersImpl {
    public ClientDTO fromClient(Client client){
        ClientDTO clientDTO = new ClientDTO();
        BeanUtils.copyProperties(client, clientDTO);
        return clientDTO;
    }

    public Client fromClientDTO(ClientDTO clientDTO){
        Client client = new Client();
        BeanUtils.copyProperties(clientDTO, client);
        return client;
    }
    public ContratAutoDTO fromContratAut (Contrat_automobile contratAutomobile) {
        ContratAutoDTO contratAutoDTO =new ContratAutoDTO();
        BeanUtils.copyProperties (contratAutomobile, contratAutoDTO);
        contratAutoDTO.setClientDTO (fromClient (contratAutomobile.getClient()));
        contratAutoDTO.setType(contratAutomobile.getClass().getSimpleName());
        return contratAutoDTO;
    }
    public Contrat_automobile fromContratAutDTO (ContratAutoDTO contratAutoDTO) {
        Contrat_automobile contratAutomobile =new Contrat_automobile();
        BeanUtils.copyProperties (contratAutoDTO, contratAutomobile);
        contratAutomobile.setClient (fromClientDTO (contratAutoDTO.getClientDTO()));
        return contratAutomobile;
    }
    public ContratHabDTO fromContratHab (Contrat_habitation contratHabitation){
        ContratHabDTO contratHabDTO=new ContratHabDTO();
        BeanUtils.copyProperties (contratHabitation, contratHabDTO);
        contratHabDTO.setClientDTO (fromClient (contratHabitation.getClient()));
        contratHabDTO.setType(contratHabitation.getClass().getSimpleName());
        return contratHabDTO;
    }
    public Contrat_habitation fromContratHabDTO (ContratHabDTO contratHabDTO){
        Contrat_habitation contratHabitation=new Contrat_habitation();
        BeanUtils.copyProperties (contratHabDTO, contratHabitation);
        contratHabitation.setClient (fromClientDTO (contratHabDTO.getClientDTO()));
        return contratHabitation;
    }

    public ContratSanteDTO fromContratSan (Contrat_sante contratSante){
        ContratSanteDTO contratSanteDTO=new ContratSanteDTO();
        BeanUtils.copyProperties (contratSante, contratSanteDTO);
        contratSanteDTO.setClientDTO (fromClient (contratSante.getClient()));
        contratSanteDTO.setType(contratSante.getClass().getSimpleName());
        return contratSanteDTO;
    }
    public Contrat_sante fromContratSanDTO (ContratSanteDTO contratSanteDTO){
        Contrat_sante contratSante=new Contrat_sante();
        BeanUtils.copyProperties (contratSanteDTO, contratSante);
        contratSante.setClient (fromClientDTO (contratSanteDTO.getClientDTO()));
        return contratSante;
    }

    public paiement fromPaiDTO(PaiementDTO paiementDTO){

        paiement pai = new paiement();
        BeanUtils.copyProperties(paiementDTO, pai);
        return pai;
    }
    public PaiementDTO fromPai(paiement pai){

        PaiementDTO paiementDTO = new PaiementDTO();
        BeanUtils.copyProperties(pai, paiementDTO);
        return paiementDTO;
    }
}