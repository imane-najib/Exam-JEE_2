package najib.imane.najibimane.web;


import lombok.AllArgsConstructor;

import najib.imane.najibimane.Exceptions.CustomerNotFoundException;
import najib.imane.najibimane.dtos.ClientDTO;
import najib.imane.najibimane.services.serviceInt;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class CustomerRestController {
    private serviceInt serviceImp;

    @GetMapping("/customers")

    public List<ClientDTO> Customers() {
        return serviceImp.listClients();
    }

    @GetMapping("/customers/search")

    public List<ClientDTO> SearchCustomers(@RequestParam(name = "keyword",defaultValue = "")String keyword) {
        return serviceImp.SearchClient("%"+keyword+"%");
    }

    @GetMapping("/customers/{id}")

    public ClientDTO getCustomer(@PathVariable(name = "id") Long customerId) throws CustomerNotFoundException {
        return serviceImp.getClient(customerId);
    }

    @PostMapping("/customers")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_ADMIN')")
    public ClientDTO saveCustomer(@RequestBody ClientDTO customerDTO) {
        return serviceImp.saveClient(customerDTO);
    }

    @PutMapping("/customers/{id}")

    public ClientDTO updateCustomer(@PathVariable(name = "id") Long customerId, @RequestBody ClientDTO customerDTO) {
        customerDTO.setId(customerId);
        return  serviceImp.updateClient(customerDTO);
    }
    @DeleteMapping("/customers/{idCustomer}")

    public void deleteCustomer(@PathVariable Long idCustomer){
        serviceImp.deleteClient(idCustomer);
    }
}
