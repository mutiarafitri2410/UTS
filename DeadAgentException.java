// Custom Exception untuk kondisi HP agent habis
public class DeadAgentException extends Exception {
    
    public DeadAgentException(String message) {
        super(message);
    }
}