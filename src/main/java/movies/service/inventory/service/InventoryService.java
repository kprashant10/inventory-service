package movies.service.inventory.service;

import movies.service.inventory.dto.LockRequest;
import org.springframework.stereotype.Service;

@Service
public interface InventoryService {
    void lockSeats(LockRequest req);
    void confirmSeats(LockRequest req);
}
