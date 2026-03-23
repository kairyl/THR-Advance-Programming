public class SpecialMenu extends Food {
    public SpecialMenu(String name, int basePrice) {
        super(name, basePrice);
    }
    
    @Override
    public int calcPrice() {
        return basePrice + 5000 + 20000;
    }
}