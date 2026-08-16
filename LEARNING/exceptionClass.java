package LEARNING;

import java.util.Scanner;

// Create a custom Exception
class customEx extends Exception {

    @Override
    public String toString() {
        return "Error found ";
    }

    @Override
    public String getMessage() {
        return "You cannot use negative dimension <...>";
    }
}

class negativeNum extends Exception{
    @Override
    public String getMessage() {
        return "You cannot enter negative because the number divided by zero is undefined";
    }
}
class InvalidBookException extends Exception{
    public InvalidBookException(String message){
        super(message);
    }
}
class Book {
    public String bookName ;
    public String authorName ;
    public int pages;
    Book(String bookName, String authorName, int pages) throws  InvalidBookException{
        this.bookName = bookName;
        this.authorName = authorName;
        this.pages = pages;
    }public String getBookName() {
        return bookName;
    }public void setBookName(String bookName) {
        this.bookName = bookName;
    } public String getAuthorName() {
        return authorName;
    }  public void setAuthorName(String authorName) {
        this.authorName = authorName;
    } public int getPages() {
        return pages;
    } public void setPages(int pages) {
        this.pages = pages;
    }
}



public class exceptionClass {

    //    Using throws in this method for other user if someone use this function
    public static int divide () throws ArithmeticException{
        Scanner scanner = new Scanner(System.in);
         int a = scanner.nextInt();
          int b =  scanner.nextInt();
        return    a/b ;
    }
    public static double calculateArea5(double area) throws customEx {
        if (area < 0) {
            throw new customEx();
        } else {
            return Math.PI * area * area;
        }
    }

    public static void main(String[] args) {
          try {
            int usingFun = divide();
            System.out.println(usingFun);
        }
        catch (ArithmeticException e){
            System.out.println();
        }
//         Using Custom exception created by my own

        Scanner sc = new Scanner(System.in);
        boolean contin = true;
        while (contin){
            System.out.println("Entre Book name : ");
            String  book = sc.nextLine();
            System.out.println("Entre author name : ");
            String authorName  = sc.nextLine();
            System.out.println("Entre  Hadith  pages nos. : ");
            int page = sc.nextInt();
            sc.nextLine();
            try {
                Book b = new Book(book, authorName, page);
                if (page < 0){
                    throw new InvalidBookException("You cannot enter negative number ! ");
                }
                System.out.println("Book Name  : " + b.getBookName());
                System.out.println("Author name : " + b.getAuthorName());
                System.out.println("Pages number : " + b.getPages() );
            }
            catch (InvalidBookException e){
                System.out.println("Error is  : " + e.getMessage());
            }
            System.out.println("Do you want to continue (yes / no ) ");
            String choice = sc.nextLine();
             contin = choice.equalsIgnoreCase("yes");
        }
        sc.close();


//        Finally block in java ==> must be executed if exception occur or not
        int  a = 100;
        int  b = 10;
        while (true) {   // loop start from here
                try {
                    System.out.println("The division of two numbers  : " + (a/b));
                }catch (Exception e ){
                    System.out.println("The error is : " + e );
                    break;  // loop end if exception occur mean b its becomes zero but
                            // finally always executed in any situation at exception
                }
                finally {  // using finally
                    System.out.println("The value of b at this point : " + b);
                }
                b--;  // increment the value of b by 1 after each round of loop
        } // loop end here
    }
}

