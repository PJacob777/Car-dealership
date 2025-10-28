package org.example.finalproject.Services;

import org.example.finalproject.model.Dealer;
import org.example.finalproject.repository.DealerRepository;
import org.example.finalproject.repository.ServiceRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CreateAssServiceImplementation implements CreateAssService{
    private final DealerRepository dealerRepository;
    private final ServiceRepository serviceRepository;

    public CreateAssServiceImplementation(DealerRepository dealerRepository, ServiceRepository serviceRepository) {
        this.dealerRepository = dealerRepository;
        this.serviceRepository = serviceRepository;
    }

    @Override
    public void createAssoc(Long idDealer, Long idService) {
        Optional<org.example.finalproject.model.Service> service = serviceRepository.findById(idService);
        Optional<Dealer> dealer = dealerRepository.findById(idDealer);
        if (service.isPresent() && dealer.isPresent()) {
            service.get().getDealers().add(dealer.get());
            dealer.get().getServices().add(service.get());
            serviceRepository.save(service.get());
            dealerRepository.save(dealer.get());
        }
    }
}
