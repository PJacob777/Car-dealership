package org.example.finalproject.Initialazier;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.finalproject.enums.TypeOfService;
import org.example.finalproject.model.Dealer;
import org.example.finalproject.model.Service;
import org.example.finalproject.repository.DealerRepository;
import org.example.finalproject.repository.ServiceRepository;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final ServiceRepository serviceRepository;
    private final DealerRepository  dealerRepository;

    @Transactional
    @EventListener
    public void atStartup(ContextRefreshedEvent event) {
//        serviceRepository.deleteAll();
//        dealerRepository.deleteAll();
//       Service service = new Service();
//       service.setName("Perfect Auto");
//       service.setAddress("address");
//       service.setOpenHour("11");
//       service.setCloseHour("23");
//       service.setSurnameOfOwners(new HashSet<>(Set.of("a","s")));
//        service.setTypeOfService(TypeOfService.UNAUTHORIZED);
//        service.setDeliveryCompanies(new HashSet<>(Set.of("asd","asda")));
//        service.setYearsOfAuthorisation(null);
//       //serviceRepository.save(service);
//       Dealer dealer = new Dealer();
//       dealer.setAddress("asd");
//       dealer.setBrands(new HashSet<>(Set.of("porsche","Opel")));
//       dealer.setSurnameOfOwner("Nowak");
//        Dealer dealer1 = new Dealer();
//        dealer1.setAddress("Warszawa");
//        dealer1.setBrands(new HashSet<>(Set.of("Porsche","Ferrari")));
//        dealer1.setSurnameOfOwner("Kowalski");
//       service.getDealers().add(dealer);
//       dealer.getServices().add(service);
//       dealerRepository.save(dealer);
//        serviceRepository.save(service);
//        dealerRepository.save(dealer1);
//        System.out.println("Service added");
    }
}
