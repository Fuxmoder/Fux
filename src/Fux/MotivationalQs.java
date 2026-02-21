package Fux;
import java.io.Serializable;

public class MotivationalQs implements Serializable {
    
    private final String Q;
    
    public MotivationalQs (String entry) {
        this.Q = entry;
    }
    
    public String getEntry() {
        return Q;
    }
}
