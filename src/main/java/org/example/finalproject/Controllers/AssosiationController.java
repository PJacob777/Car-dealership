package org.example.finalproject.Controllers;

import org.example.finalproject.Services.CreateAssService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ass")
public class AssosiationController {
    private final CreateAssService createService;

    public AssosiationController(CreateAssService createService) {
        this.createService = createService;
    }
    @PostMapping("/dealer/{dealerId}/service/{serviceId}")
    public ResponseEntity<Void> createAssosiation(@PathVariable Long dealerId, @PathVariable Long serviceId) {
        createService.createAssoc(dealerId,serviceId);
        return ResponseEntity.noContent().build();
    }
}
