public class Dvd extends Product {
    private double runtime;
    
    public Dvd(String title, int releaseYear, double price, double runtime) {
        super(title, releaseYear, price);
        this.runtime = runtime;
    }
    
    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Runtime: " + (int)runtime + " minutes");
    }
}