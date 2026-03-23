import java.util.*;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String characterName = sc.nextLine();
        
        String[] names = sc.nextLine().split(" ");
        Queue<String> suspects = new LinkedList<>();
        for (String name : names) {
            suspects.add(name);
        }
        
        Stand stand;
        switch (characterName) {
            case "Jotaro":  stand = new Jotaro();  break;
            case "Josuke":  stand = new Josuke();  break;
            case "Okuyasu": stand = new Okuyasu(); break;
            case "Koichi":  stand = new Koichi();  break;
            case "Rohan":   stand = new Rohan();   break;
            default:        stand = new Detective(); break;
        }
        
        Stack<String> arrested = stand.expose(suspects);
        stand.printResult(arrested);
    }
}