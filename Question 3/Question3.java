public class Question3 {
    public static void main(String[] args) {
        Food f = new Food("Beef Rendang", 15000);
        RegularMenu r = new RegularMenu("Chicken Ramen", 20000);
        SpecialMenu s = new SpecialMenu("Fiery Fried Rice", 80000);
        
        f.getInfo();
        System.out.println();
        r.getInfo();
        System.out.println();
        s.getInfo();
    }
}