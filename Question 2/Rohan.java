import java.util.*;

public class Rohan extends Stand {
    public Rohan() {
        super("Rohan");
    }

    @Override
    public Stack<String> expose(Queue<String> suspects) {
        Stack<String> arrested = new Stack<>();
        
        for (String name : suspects) {
            String reversed = new StringBuilder(name).reverse().toString();
            
            if (name.equals(reversed)) {
                arrested.push(name);
            }
        }
        
        return arrested;
    }
}