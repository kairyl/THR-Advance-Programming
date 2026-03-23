public class Food {
    protected String name;
    protected int basePrice;
    
    public Food(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }
    
    public int calcPrice() {
        return basePrice + 5000;
    }
    
    public void getInfo() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + calcPrice());
    }
}