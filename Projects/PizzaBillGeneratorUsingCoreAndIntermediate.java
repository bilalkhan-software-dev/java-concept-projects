package Projects;

import java.util.Scanner;

class Pizza{
    private  int price ;
    public boolean pizzaVegOrNonVeg;
      public final int cheesePrice = 50;
      public final int extraToppingsPrice = 100;
      public final int bagPrice = 15;
    private int basePizzaPrice;

    public Pizza(boolean pizzaVegOrNonVeg) {
        this.pizzaVegOrNonVeg = pizzaVegOrNonVeg;
        if (this.pizzaVegOrNonVeg ){
            this.price = 400;
        }else {
            this.price = 350;
        }
        basePizzaPrice = this.price;
        menu();
    }

    public void addExtraCheese(){
        this.price += cheesePrice;
        System.out.println("Extra cheese added ");
    }
    public void addExtraToppings (){
        this.price += extraToppingsPrice ;
        System.out.println("Extra Toppings added");
    }
    public void peckedItInBag(){
        this.price += bagPrice;
        System.out.println("Successfully packed it in bag ");
    }
    public void getBill(){
        System.out.println("Enter 1 by 1 what you Selected  ");
                Scanner sc = new Scanner(System.in);
            int opt = sc.nextInt();
        if (opt ==1 ){
            System.out.println("Pizza price : " + basePizzaPrice);
            System.out.println("Cheese price : " + this.cheesePrice);
            System.out.println("Grand Total : " + this.price);
        } else if (opt==2) {
            System.out.println("Pizza price : " + basePizzaPrice);
            System.out.println("Topping price: " + this.extraToppingsPrice);
            System.out.println("Grand total : " + this.price);
        } else if (opt==3) {
            System.out.println("Pizza price : " + basePizzaPrice);
            System.out.println("Bag price : " + this.bagPrice);
            System.out.println("Grand total : " + this.price);
        } else if (opt==12) {
            System.out.println("Pizza price : " + basePizzaPrice);
            System.out.println("Cheese price : " + this.cheesePrice);
            System.out.println("Topping price: " + this.extraToppingsPrice);
            System.out.println("Grand total : " + this.price);
        } else if (opt==13) {
            System.out.println("Pizza price : " + basePizzaPrice);
            System.out.println("Cheese price : " + this.cheesePrice);
            System.out.println("Bag price : " + this.bagPrice);
            System.out.println("Grand Total : " + this.price);
        } else if (opt==23) {
            System.out.println("Pizza price : " + basePizzaPrice);
            System.out.println("Topping price: " + this.extraToppingsPrice);
            System.out.println("Bag price : " + this.bagPrice);
            System.out.println("Grand Total : " + this.price);
        } else if (opt==123) {
            System.out.println("Pizza price : " + basePizzaPrice);
            System.out.println("Cheese price : " + this.cheesePrice);
            System.out.println("Topping price: " + this.extraToppingsPrice);
            System.out.println("Bag price : " + this.bagPrice);
            System.out.println("Grand Total : " + this.price);
        }else {
            System.out.println("Enter valid option ");
        }
        menu();
    }
    public void bill(){
        System.out.println("Pizza price : " + basePizzaPrice);
        System.out.println("Grand Total : " + this.price);
    }
    public void menu(){
        while (true) {
            System.out.println("1. Add Extra cheese ");
            System.out.println("2. Add Extra toppings");
            System.out.println("3. Packed it in bag ");
            System.out.println("4. For check bill details ");
            System.out.println("5. Get Bill  ");
            System.out.println("6. Exit ");
            try {
                Scanner sc = new Scanner(System.in);
                int opt = sc.nextInt();
                switch (opt) {
                    case 1:
                        addExtraCheese();
                        break;
                    case 2:
                        addExtraToppings();
                        break;
                    case 3:
                        peckedItInBag();
                        break;
                    case 4:
                        getBill();
                        break;
                        case 5:
                            bill();
                            break;
                    case 6:
                        System.out.println("Thanks for using the Pizza bill generator  ");
                        System.out.println("Exiting  ........");
                        System.exit(0);
                    default:
                        System.out.println("Please enter valid option !");
                } // switch statement ends here
            } catch (Exception e) {
                System.out.println("Error occur you might be enter valid option");
            }
        } // while loop ends here
    } // main methods ends  here
}
public class PizzaBillGeneratorUsingCoreAndIntermediate {
    public static void main(String[] args) {
            Pizza basePizza = new Pizza(true);
    }
}
