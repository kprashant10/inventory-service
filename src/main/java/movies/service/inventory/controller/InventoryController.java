package movies.service.inventory.controller;

import movies.service.inventory.dto.LockRequest;
import movies.service.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping("/lock")
    public String lock(@RequestBody LockRequest req) {
        service.lockSeats(req);
        return "LOCKED";
    }

    @PostMapping("/confirm")
    public String confirm(@RequestBody LockRequest req) {
        service.confirmSeats(req);
        return "CONFIRMED";
    }
}
