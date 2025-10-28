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
public class DealerServiceImplementation implements DealerService {
    private final DealerRepository dealerRepository;
    private final ServiceRepository serviceRepository;

    public DealerServiceImplementation(DealerRepository dealerRepository,ServiceRepository serviceRepository) {
        this.dealerRepository = dealerRepository;
        this.serviceRepository =serviceRepository;
    }

    @Override
    public List<Dealer> findAll() {
        return dealerRepository.findAll();
    }

    @Override
    public Set<Service> findServicesByDealer(long id) {
        Optional<Dealer> byId = dealerRepository.findById(id);
        if (byId.isPresent()) {
            Dealer dealer = byId.get();
            return dealer.getServices();
        }
        return new HashSet<>();
    }
}
