package najib.imane.najibimane.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import najib.imane.najibimane.Exceptions.CustomerNotFoundException;
import najib.imane.najibimane.dtos.*;
import najib.imane.najibimane.entities.*;
import najib.imane.najibimane.enums.NCouv;
import najib.imane.najibimane.enums.TypeLog;
import najib.imane.najibimane.mappers.MappersImpl;
import najib.imane.najibimane.respositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor

public class ServiceImpl implements serviceInt{
    private ContratAssRepository contratAssRepository;
    private ClientRepository clientRepository;
    private PaiementRepository paiementRepository;
    private MappersImpl dtoMapper;
    @Override
    public ClientDTO saveClient(ClientDTO clientDTO) {
        Client client = dtoMapper.fromClientDTO(clientDTO);
        Client savedClient = clientRepository.save(client);
        return dtoMapper.fromClient(savedClient);
    }

    @Override
    public ContratSanteDTO saveContratSant(double montant, double taux_couv, Long clientId, int duree, NCouv nCouv, int nbCou) {
        return null;
    }

    @Override
    public ContratHabDTO saveContratHAB(double montant, double taux_couv, Long clientId, TypeLog typeLog, String adresse, double superficie) {
        return null;
    }

    @Override
    public ContratAutoDTO saveContratAut(double montant, double taux_couv, Long clientId, String numero_imm, String marque, String modele) {
        return null;
    }

    @Override
    public List<ClientDTO> listClients() {
        List<Client> customers = clientRepository.findAll();
        List<ClientDTO> clientsDTOs = customers.stream().map(customer -> dtoMapper.fromClient(customer)).collect(Collectors.toList());
        return clientsDTOs;
    }

    @Override
    public ContratAssDTO getContratAss(String creditId) {
        return null;
    }

    @Override
    public List<ContratAssDTO> contrats() {
        return List.of();
    }

    @Override
    public ClientDTO getClient(Long clientId) throws CustomerNotFoundException {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        ClientDTO clientDTO = dtoMapper.fromClient(client);

        return clientDTO;
    }

    @Override
    public ClientDTO updateClient(ClientDTO customerDTO) {
        Client client = dtoMapper.fromClientDTO(customerDTO);
        Client savedClient = clientRepository.save(client);
        return dtoMapper.fromClient(savedClient);
    }

    @Override
    public void deleteClient(Long clientId) {
        clientRepository.deleteById(clientId);
    }

    @Override
    public List<ClientDTO> SearchClient(String keyword) {
        List<Client> customers = clientRepository.searchCustomer(keyword);
        List<ClientDTO> customerDTOS =  customers.stream().map(customer -> dtoMapper.fromClient(customer)).collect(Collectors.toList());
        return customerDTOS;
    }
}
