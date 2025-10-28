package org.example.finalproject.Services;


import org.example.finalproject.model.Dealer;
import org.example.finalproject.model.Service;

import java.util.List;
import java.util.Set;

public interface ServiceService {
    List<Service> findAll();
    Set<Dealer> findAllDealersForService(long id);

}
