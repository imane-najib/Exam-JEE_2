package najib.imane.najibimane.services;


import najib.imane.najibimane.Exceptions.CustomerNotFoundException;
import najib.imane.najibimane.dtos.*;
import najib.imane.najibimane.enums.*;

import java.util.List;

public interface serviceInt {
    ClientDTO saveClient(ClientDTO clientDTO);
    ContratSanteDTO saveContratSant(double montant, double taux_couv, Long clientId, int duree, NCouv nCouv,int nbCou);
    ContratHabDTO saveContratHAB(double montant, double taux_couv, Long clientId, TypeLog typeLog,String adresse,double superficie);
    ContratAutoDTO saveContratAut(double montant, double taux_couv, Long clientId,String numero_imm,String marque,String modele);
    List<ClientDTO> listClients();
    ContratAssDTO getContratAss(String creditId) ;


    List<ContratAssDTO> contrats();

    ClientDTO getClient(Long clientId) throws CustomerNotFoundException;

    ClientDTO updateClient(ClientDTO customerDTO);

    void deleteClient(Long clientId);






    List<ClientDTO> SearchClient(String keyword);
}

