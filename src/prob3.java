public class prob3 {
    static class Book{
        private String title, author;
        public Book(String title, String author){
            this.title=title;
            this.author=author;
        }
        public String getTitle(){
            return title;
        }
    }
    static class professor{
        private String name;
        public professor(String name){
            this.name=name;
        }
        public String getName(){
            return name;
        }
    }
    static class LibrarySystem{
        public void checkout(professor p, Book b){
            System.out.println(p.getName()+"has checked out "+b.getTitle()+" for research");

        }


    }
    public static void main(){
        professor prof=new professor("Dr Smith");
        Book book=new Book("AI","Stuart Russell");
        LibrarySystem libr= new LibrarySystem();
        libr.checkout(prof,book);
    }
}
