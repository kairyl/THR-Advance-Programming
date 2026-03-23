import java.util.*;

public class Josuke extends Stand {
    public Josuke() {
        super("Josuke");
    }
    
    @Override
    public Stack<String> expose(Queue<String> suspects) {
        Stack<String> arrested = new Stack<>();
        
        for (String name : suspects) {
            if (name.toLowerCase().startsWith("k")) {
                arrested.push(name);
            }
        }
        
        return arrested;
    }
}