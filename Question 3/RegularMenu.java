public class RegularMenu extends Food {
    public RegularMenu(String name, int basePrice) {
        super(name, basePrice);
    }
    
    @Override
    public int calcPrice() {
        return basePrice + 5000 + 10000;
    }
}