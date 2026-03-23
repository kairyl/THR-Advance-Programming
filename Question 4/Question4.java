public class Question4 {
    public static void main(String[] args) {
        Dvd dvd = new Dvd("Baby be Mine", 1982, 50000, 4);
        Magazine mag = new Magazine("Nintendo Power #82", 1997, 25000, "Nintendo", 36);
        Vinyl vinyl = new Vinyl("Song of The Wind", 1967, 350000, 12);
        
        dvd.getDescription();
        System.out.println();
        mag.getDescription();
        System.out.println();
        vinyl.getDescription();
    }
}