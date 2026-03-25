package movies.service.inventory.repository;

import movies.service.inventory.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByShowIdAndSeatNumberIn(String showId, List<String> seats);
}
