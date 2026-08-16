package Projects;

class cannotDivideByZero extends Exception {
    public cannotDivideByZero(String message) {
        super(message);
    }
//    public void throwError(int n) throws cannotDivideByZero {
//        try {
//            if (n < 0) {
//                throw new cannotDivideByZero("You cannot enter zero for dividing ");
//            }
//        } catch (cannotDivideByZero e) {
//            System.out.println("You cannot enter zero for dividing ");
//        }
//    }
}
class InvalidInputException extends Exception{
    public InvalidInputException(String message){
        super(message);
    }
}
class maxInputException extends Exception{
    public maxInputException(String msg){
        super(msg);
    }
}
class maxMultipliesException extends Exception{
    public maxMultipliesException(String msg){
        super(msg);
    }
}

class CustomCalculator{
    public double add(int a, int b)throws maxInputException , InvalidInputException{
        if (a>100000 || b>100000){
            throw new maxInputException("You cannot enter higher than 100000");
        }
        if (a==8 || b==9){
            throw new InvalidInputException("Invalid Input found ! ");
        }
        return(double) a + b ;
    }  public double sub(int a, int b)throws  InvalidInputException{
        if (a==8 || b==9){
            throw new InvalidInputException("Invalid Input found ! ");
        }
        return (double) a - b ;
    }  public double mul(int a, int b)throws maxMultipliesException , InvalidInputException{
        if (a>100000 || b>100000){
            throw new maxMultipliesException("You cannot enter higher than 100000");
        }
        if (a==8 || b==9){
            throw new InvalidInputException("Invalid Input found ! ");
        }
        return (double) a * b ;
    }  public double divide(int a, int b)throws cannotDivideByZero , InvalidInputException{
        if (b==0){
            throw new cannotDivideByZero("You cannot enter any number divide by 0");
        }
        if (a==8 || b==9){
            throw new InvalidInputException("Invalid Input found ! ");
        }
        return (double) a / b ;
    }
}
public class CustomCalculatorUsingExceptionAndError {
    public static void main(String[] args) throws InvalidInputException, maxInputException , maxMultipliesException , cannotDivideByZero {
//        Exercise 6: You have to create a custom calculator with following operations:
//        1. + -> Addition
//        2. - -> Subtraction
//        3. * -> Multiplication

//        4. / -> Division
//        which throws the following exceptions:
//        1. Invalid input Exception ex: 8 & 9
//        2. Cannot divide by 0 Exception
//        3. Max Input Exception if any of the inputs is greater than 100000
//        4. Max Multiplier Reached Exception - Don't allow any multiplication input to be greater than 7000
        CustomCalculator c = new CustomCalculator();
        try {

            System.out.println(c.add(8, 9));
        }catch (InvalidInputException e ){
            System.out.println(e);
        }

    }
}
