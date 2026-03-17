public class Library {
    private String name;

    public Library(String name, String address) {
        this.name = name;
     }

     public String getName() {
         return name;
     }

     public class Book {
            private String title;
            private String author;

            public Book(String title) {
                this.title = title;
                this.author = author;
            }

            public String getTitle() {
                return title;
            }
            public String getAuthor(){
                return author;
            }

            public void bookLabel() {
                System.out.println("Book: " + title + " by " + author + " from library: " + Library.this.name);
            }


     }


}
