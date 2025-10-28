package org.example.finalproject.Controllers;

import org.example.finalproject.Services.ServiceService;
import org.example.finalproject.model.Dealer;
import org.example.finalproject.model.Service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/service")
public class ServiceController {
    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }
    @GetMapping("/all")
    public ResponseEntity<List<Service>> findAllServices() {
        List<Service> all = serviceService.findAll();
        if (all.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(all);
    }
    @GetMapping("/dealers/{id}")
    public ResponseEntity<Set<Dealer>> fingAllDealerForServiceByID(@PathVariable long id) {
        Set<Dealer> allDealersForService = serviceService.findAllDealersForService(id);
        if (allDealersForService.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(allDealersForService);
    }
}
