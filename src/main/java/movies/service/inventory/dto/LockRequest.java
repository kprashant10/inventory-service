package movies.service.inventory.dto;

import java.util.List;

public class LockRequest {

    private String showId;
    private List<String> seats;
    private String userId;

    public LockRequest() {}

    public LockRequest(String showId, List<String> seats, String userId) {
        this.showId = showId;
        this.seats = seats;
        this.userId = userId;
    }

    public String getShowId() { return showId; }
    public List<String> getSeats() { return seats; }
    public String getUserId() { return userId; }

    public void setShowId(String showId) { this.showId = showId; }
    public void setSeats(List<String> seats) { this.seats = seats; }
    public void setUserId(String userId) { this.userId = userId; }
}
