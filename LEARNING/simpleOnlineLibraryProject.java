package LEARNING;

import java.util.Scanner;

class Library{
    String [] books;
    int no_of_books;
    Library (){
         this.books  =  new String[100];
            this.no_of_books = 0;
    }
    public void addBook(String books){
        this.books[no_of_books] = books;   // Start from 0 increment by 1
        no_of_books ++;
        System.out.println(books + "Books has added");
    }
    public void showAvailableBooks(){
        System.out.println("Available Books are ");
            for (String book: this.books){
                if (book == null){
                    continue;  // null are because of void method
                }
                System.out.println(" * " + book);
            }
    }
    public void  issueBooks(String book){
        for (int i=0; i<this.books.length; i++){
            if (this.books[i].equalsIgnoreCase(book)) {
                System.out.println( book + " Exist you can avail its forYou ");
                this.books[i] = null;
                return;
            }
        }
        System.out.println("This book does not exist");
    }
    public void returnBook(String book){
//        addBook(book);
    this.books[no_of_books] = book;
    }
}
public class simpleOnlineLibraryProject {
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);
//        You have to implement a library using arrayList Class "Library"
//        Methods: addBook, issueBook, returnBook, showAvailableBooks
//        Properties: Array to store the available books,
//        Array to store the issued books


        Library bookManagement  = new Library() ;
        bookManagement.addBook("Data Structures ");
        bookManagement.addBook("Algorithm ");
        bookManagement.addBook("Calculus and Analytical Geometry ");
        bookManagement.showAvailableBooks();// Show added books

        bookManagement.issueBooks("Data structures ");
        System.out.println("After issuing a book \n");
        bookManagement.showAvailableBooks();  // issued books not printed
        bookManagement.returnBook("Data structures ");
        System.out.println("After return a book \n");
        bookManagement.showAvailableBooks();
    }
}
