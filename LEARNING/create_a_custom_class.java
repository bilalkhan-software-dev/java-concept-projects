package LEARNING;

class Employee {
    int age;
    int id;
    int salary ;
    String name;

    public void printDetails (){
        System.out.println(" I am " + age +  "  years old ");
        System.out.println("My id is : " + id);
        System.out.println("My name is : " + name);
    }
    public int getSalary(){
        return salary ;
    }
    public String getName (){
        return name ;
    }
    public void setName (String n ){
        name = n;
    }
}
class CellPhone {
    public void ring (){
        System.out.println("Phone is ringing .... ");
    }
    public void vibrate (){
        System.out.println("Phone is vibrating .... ");
    }
    public void pickTheCall(){
        System.out.println("Please pick the call ! ");
    }
}

class Rectangle {
    int length ;
    int width;
    public int areaOfRectangle (){
        return length * width ;
    }
    public int perimeterOfRectangle(){
        int i = length + width;
         int result  = 2 * i ;
        return  result;
    }
}

public class create_a_custom_class {
    public static void main(String[] args) {
        // Declaration of class
//        Employee bilal = new Employee();
//        bilal.age = 18;
//       bilal.id = 24 ;
//        bilal.name = "Bilal Khan ";
//        1st Method time consuming
//        System.out.println(bilal.age  + " "+ bilal.id + " " +  bilal.name);

//        2nd Method time saving and reusability
//        bilal.printDetails();

//                      { PROBLEM }
//        bilal.setName("bilal khan");
//        bilal.salary = 233000;
//        System.out.println(bilal.getName());
//        System.out.println(bilal.getSalary());


        //                      { PROBLEM }
    CellPhone samsung = new CellPhone();
        System.out.println("Samsung Model calling system");
    samsung.ring();
    samsung.vibrate();
    samsung.pickTheCall();

    CellPhone iphone = new CellPhone();
        System.out.println("Iphone Model calling system ");
    iphone.pickTheCall();
        System.out.println("Because ");
    iphone.vibrate();
    iphone.ring();

        //                      { PROBLEM }

        Rectangle value =  new Rectangle();
        value.length = 2;
        value.width = 4;
       System.out.println(value.areaOfRectangle());
        System.out.println(value.perimeterOfRectangle());

    }
}
