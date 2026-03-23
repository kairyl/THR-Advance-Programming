public class Product {
    protected String title;
    protected int releaseYear;
    protected double price;
    
    public Product(String title, int releaseYear, double price) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.price = price;
    }
    
    public void getDescription() {
        System.out.println("Title: " + title);
        System.out.println("releaseYear: " + releaseYear);
        System.out.println("Price: " + (int)price);
    }
}