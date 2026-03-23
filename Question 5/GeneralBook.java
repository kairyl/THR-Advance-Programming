    public class GeneralBook extends Book {
        private String genre;

        public GeneralBook(String title, String author, int yearOfPublication, String genre){
            super(title, author, yearOfPublication);
            this.genre = genre;
        }

        @Override
        public void getInfo() {
            super.getInfo();
            System.out.println("Genre: " + genre);
        }
    }