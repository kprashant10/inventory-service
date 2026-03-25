package movies.service.inventory.config;

import movies.service.inventory.entity.Seat;
import movies.service.inventory.entity.SeatStatus;
import movies.service.inventory.repository.SeatRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(SeatRepository repo) {
        return args -> {
            for (int i = 1; i <= 10; i++) {
                Seat s = new Seat();
                s.setShowId("S1");
                s.setSeatNumber("A" + i);
                s.setStatus(SeatStatus.AVAILABLE);
                repo.save(s);
            }
        };
    }
}
