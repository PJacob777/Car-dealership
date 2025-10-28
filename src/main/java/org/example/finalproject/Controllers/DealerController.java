package org.example.finalproject.Controllers;

import org.example.finalproject.Services.DealerService;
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
@RequestMapping("/dealer")
public class DealerController {
    private final DealerService dealerService;

    public DealerController(DealerService dealerService) {
        this.dealerService = dealerService;
    }
    @GetMapping("/all")
    public ResponseEntity<List<Dealer>> findAllDealers() {
        List<Dealer> all = dealerService.findAll();
        if (all.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(all);
    }
    @GetMapping("/{id}/services")
    public ResponseEntity<Set<Service>> findAllServiesForDealerByID(@PathVariable long id) {
        Set<Service> allDealersForService = dealerService.findServicesByDealer(id);
        if (allDealersForService.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(allDealersForService);
    }
}
