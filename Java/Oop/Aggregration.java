class Book{
    String title;
    int pages;

    Book(String title,int pages){
        this.title=title;
        this.pages=pages;
    }
 String displayInfo(){
        return this.title+" ("+this.pages+" pages)";
 }
}
class Library{
    String name;
    int year;
    Book[] books;

    Library(String name,int year,Book[] books){
        this.name=name;
        this.year=year;
        this.books=books;
    }
    void display(){
        System.out.println("The "+this.year+" "+this.name);
        System.out.println("Books Available");
        for(Book book:books){
            System.out.println(book.displayInfo());
        }
    }

}


public class Aggregration {
    public static void main(String[] args){
      Book book1=new Book("The man",422);
        Book book2=new Book("The man1",429);
        Book book3=new Book("The man2",425);
    Book[] books={book1,book2,book3};
    Library library=new Library("Hyderbad ts",2011,books);
     library.display();

    }
}
