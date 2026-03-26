package movies.service.inventory.repository;

import jakarta.persistence.LockModeType;
import movies.service.inventory.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)   // 🔥 CONCURRENCY LOCK
    @Query("SELECT s FROM Seat s WHERE s.showId = :showId AND s.seatNumber IN :seats")
    List<Seat> findSeatsForUpdate(String showId, List<String> seats);}
