import java.util.*;

public class Koichi extends Stand {
    public Koichi() {
        super("Koichi");
    }

    @Override
    public Stack<String> expose(Queue<String> suspects) {
        Stack<String> arrested = new Stack<>();
        
        for (String name : suspects) {
            int vowelCount = 0;
            
            for (int i = 0; i < name.length(); i++) {
                char c = name.toLowerCase().charAt(i);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowelCount++;
                }
            }
            
            if (vowelCount >= 3) {
                arrested.push(name);
            }
        }
        
        return arrested;
    }
}