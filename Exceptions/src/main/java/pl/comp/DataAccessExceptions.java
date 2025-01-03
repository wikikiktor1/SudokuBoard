package pl.comp;

public class DataAccessExceptions extends Exceptions {
    public DataAccessExceptions(String message) {
        super(message);
    }

    public DataAccessExceptions(String message, Throwable cause) {
        super(message, cause);
    }
}
