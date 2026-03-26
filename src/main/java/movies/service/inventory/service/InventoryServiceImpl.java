package movies.service.inventory.service;

import jakarta.transaction.Transactional;
import movies.service.inventory.dto.LockRequest;
import movies.service.inventory.entity.Seat;
import movies.service.inventory.entity.SeatStatus;
import movies.service.inventory.exception.SeatNotAvailableException;
import movies.service.inventory.exception.UnauthorizedSeatException;
import movies.service.inventory.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService{

    @Autowired
    private SeatRepository repo;

    @Transactional
    public void lockSeats(LockRequest req) {
        List<Seat> seats = repo.findSeatsForUpdate(req.getShowId(), req.getSeats());

        for (Seat s : seats) {
            if (s.getStatus() != SeatStatus.AVAILABLE)
                throw new SeatNotAvailableException("Seat already booked: " + s.getSeatNumber());

            s.setStatus(SeatStatus.LOCKED);
            s.setLockedBy(req.getUserId());
        }
        repo.saveAll(seats);
    }

    @Transactional
    public void confirmSeats(LockRequest req) {
        List<Seat> seats = repo.findSeatsForUpdate(req.getShowId(), req.getSeats());

        for (Seat s : seats) {
            if (!req.getUserId().equals(s.getLockedBy()))
                throw new UnauthorizedSeatException("Unauthorized");

            s.setStatus(SeatStatus.BOOKED);
        }
        repo.saveAll(seats);
    }
}