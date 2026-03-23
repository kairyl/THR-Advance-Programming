import java.util.*;

public class Okuyasu extends Stand {
    public Okuyasu() {
        super("Okuyasu");
    }
    
    @Override
    public Stack<String> expose(Queue<String> suspects) {
        Stack<String> arrested = new Stack<>();
        
        for (String name : suspects) {
            boolean hasDouble = false;
            
            for (int i = 1; i < name.length(); i++) {
                if (name.charAt(i) == name.charAt(i-1)) {
                    hasDouble = true;
                    break;
                }
            }
            
            if (hasDouble) {
                arrested.push(name);
            }
        }
        
        return arrested;
    }
}