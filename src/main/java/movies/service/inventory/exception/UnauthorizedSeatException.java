package movies.service.inventory.exception;

public class UnauthorizedSeatException extends RuntimeException {
    public UnauthorizedSeatException(String msg) { super(msg); }
}
