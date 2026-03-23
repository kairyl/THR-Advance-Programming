import java.util.*;

public class Stand {
    protected String ownerName;
    
    public Stand(String ownerName) {
        this.ownerName = ownerName;
    }
    
    public Stack<String> expose(Queue<String> suspects) {
        return new Stack<>();
    }
        
    public void printResult(Stack<String> arrested) {
        if (arrested.isEmpty()) {
            System.out.println(ownerName + " exposed no one.");
        } else {
            System.out.println(ownerName + " exposed someone!");
        }
        System.out.println("Arrested: " + arrested);
    }
}