import java.util.*;

public class Jotaro extends Stand {
    
    public Jotaro() {
        super("Jotaro");
    }
    
    @Override
    public Stack<String> expose(Queue<String> suspects) {
        Stack<String> arrested = new Stack<>();
        
        for (String name : suspects) {
            if (name.length() <= 3) {
                arrested.push(name);
            }
        }
        
        return arrested;
    }
}