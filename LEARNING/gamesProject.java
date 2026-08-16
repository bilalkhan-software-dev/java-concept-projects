package LEARNING;
import java.util.Random;
import java.util.Scanner;

class  Games {
    public int numberForRandom ;
    public int noOfGuesses = 0 ;
    public int inputByUser ;

    public int getNoOfGuesses() {
        return noOfGuesses;
    }

    public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
    }
    Games (){
        Random rand = new Random();
            this.numberForRandom =  rand.nextInt(100);
  }
  void takeUserInput(){
      System.out.print("Enter your guess : ");
        Scanner input = new Scanner(System.in);
       this.inputByUser = input.nextInt();
  }
    boolean isCorrectNm (){
        noOfGuesses ++;
        if (inputByUser < 1  || inputByUser> 100) {
            System.out.println("You number is Invalid \n Number range from 1 to 100 ");
        }
        else if (inputByUser == numberForRandom){
            System.out.println("You win \n Its possible in " + noOfGuesses + " tries");
            return  true;
        }
        else if (inputByUser < numberForRandom) {
            System.out.println("Your guess is too low ..... Try Again  ");
        }
        else {
            System.out.println("Your guess is too high .... Try Again ");
        }
            return false;
    }
        }





public class gamesProject {
    public static void main(String[] args) {
        // guess Correct numbers

        Games play = new Games();
        boolean b = false;
        while (!b) {
            play.takeUserInput();
            b = play.isCorrectNm();
            System.out.println(b);
        }
            System.out.println("Random number is : " + play.numberForRandom);
        System.out.println("Your Guess number is : " + play.inputByUser);
    }
}


