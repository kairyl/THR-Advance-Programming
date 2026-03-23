import java.util.*;

class PairSorter {
    private Stack<String> inputStack = new Stack<>();
    private Stack<String> resultStack = new Stack<>();
    private HashMap<String, Integer> monthMap = new HashMap<>();


    public PairSorter() {
        monthMap.put("january", 1);
        monthMap.put("february", 2);
        monthMap.put("march", 3);
        monthMap.put("april", 4);
        monthMap.put("may", 5);
        monthMap.put("june", 6);
        monthMap.put("july", 7);
        monthMap.put("august", 8);
        monthMap.put("september", 9);
        monthMap.put("october", 10);
        monthMap.put("november", 11);
        monthMap.put("december", 12);
    }
    
    public void pushInput(String[] words) {
        for (String word : words) {
            inputStack.push(word);
        }
    }
    
    public void sortAndPush() {
    List<String[]> pairs = new ArrayList<>();
    
    while (!inputStack.isEmpty()) {
        String month = inputStack.pop();
        String name = inputStack.pop();
        pairs.add(new String[]{name, month});
    }
    
    pairs.sort((a, b) -> {
        int monthA = monthMap.get(a[1].toLowerCase());
        int monthB = monthMap.get(b[1].toLowerCase());
        return monthA - monthB;
    });
    
    for (String[] pair : pairs) {
        resultStack.push(pair[0]); // nama
        resultStack.push(pair[1]); // bulan
    }
}
    
    public Stack<String> getResult() {
        return resultStack;
    }
}

public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] words = input.split(" ");

        PairSorter sorter = new PairSorter();
        sorter.pushInput(words);
        sorter.sortAndPush();

        System.out.println(sorter.getResult());
    }
}