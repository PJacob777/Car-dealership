package org.example.finalproject.Services;

import org.example.finalproject.model.Dealer;
import org.example.finalproject.model.Service;
import org.example.finalproject.repository.DealerRepository;
import org.example.finalproject.repository.ServiceRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@org.springframework.stereotype.Service
public class ServiceServiceImplementation implements ServiceService {
    private final ServiceRepository serviceRepository;
    private final DealerRepository dealerRepository;

    public ServiceServiceImplementation(ServiceRepository serviceRepository, DealerRepository dealerRepository) {
        this.serviceRepository = serviceRepository;
        this.dealerRepository = dealerRepository;
    }

    @Override
    public List<Service> findAll() {
        return serviceRepository.findAll();
    }

    @Override
    public Set<Dealer> findAllDealersForService(long id) {
        Optional<Service> byId = serviceRepository.findById(id);
        if(byId.isPresent()){
            Service service = byId.get();
            return service.getDealers();
        }
        return new HashSet<>();
    }
}
