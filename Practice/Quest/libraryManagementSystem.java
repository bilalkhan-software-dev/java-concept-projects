package Practice.Quest;

import java.util.ArrayList;
import java.util.Scanner;

class Book{
    public String BookName ;
    public String BookAuthorName ;
    public String BookId ;

    public String getBookAuthorName() {
        return BookAuthorName;
    }

    public String getBookName() {
        return BookName;
    }

    public Book(String bookName, String bookAuthorName) {
        BookName = bookName;
        BookAuthorName = bookAuthorName;
//        BookId = bookId;
    }
    @Override
    public String toString() {
        return "Book : " + BookName + " \n" +  "Author name : " + BookAuthorName +  "\n";
    }
}
class Library{
    public ArrayList<Book> bookArrayList;
    public Scanner input ;

    public Library(ArrayList<Book> b) {
        bookArrayList = new ArrayList<>();
        input = new Scanner(System.in);
    }
    public void addBook( ) {
        while (true) {
            int count =0 ;
            System.out.println("Enter 1 for Adding Book or exit to stop");
            String c = input.nextLine();
            if (c.equalsIgnoreCase("exit")) {
                break;
            } else {
                System.out.println("Enter Book name : ");
                String BookName = input.nextLine();
                System.out.println("Enter Author name : ");
                String BookAuthorName = input.nextLine();
                Book book = new Book(BookName, BookAuthorName);
                bookArrayList.add(book);
                count++;
                System.out.println("The Books added Successfully ...");
            }
        }
    }
    public  void viewAllBook(){
        if (bookArrayList.isEmpty()){
            System.out.println("No Books present in the Library ");
            System.out.println("please add some book");
        }
        else {
            for (Book book : bookArrayList) {
                System.out.println(book);
            }
        }
    }
    public void removeBook(){
        System.out.println("Enter the name of Book to remove ");
        String  nameOFBookToRemove  = input.nextLine();
         Book booktoRemove = null;
        for ( Book b : bookArrayList){
            if (b.getBookName().equalsIgnoreCase(nameOFBookToRemove)){
                booktoRemove = b ;
                break;
            }
        }
        if (booktoRemove!=null){
            bookArrayList.remove(nameOFBookToRemove);
            System.out.println("Book Removed   successfully ..");
        }
        else {
            System.out.println("Book not found !");
        }
    }

}

public class libraryManagementSystem {

    public static void main(String[] args) {

        Scanner  sc = new Scanner(System.in);
        ArrayList<Book> b2 = new ArrayList<>();
         Library l = new  Library(b2);
        b2.add(new  Book("arrayList", "Phillips"));
        b2.add(new  Book("php", "filly"));
        b2.add(new  Book("hp", "Pop"));
        while (true) {
            System.out.println("1. Show Available Books ");
            System.out.println("2. Add Books ");
            System.out.println("3. Remove Book");
            System.out.println("4. Existing ....");
            int choice = sc.nextInt();
            int count =0;
            switch (choice) {
                case 1:
                    System.out.println("The Available Books  ");
                    l.viewAllBook();
                    break;
                case 2:
                    l.addBook();
                    break;
                case 3:
                    System.out.println("Removing Books");
                    l.removeBook();
                    break;
                case 4:
                    System.out.println("Exit ...");
                    System.exit(0);
                default:
                    System.out.println("Invalid Option .. ");
            }
        }
    }









}


