package LEARNING;


import java.util.Scanner;

class circle{
    private float radius ;
            final float pi =  3.14159f ;
            public void  setArea(int  n){
                if (n<=0){
                    System.out.println("Please Enter a positive a integer ");
                }
                else {
                    radius = n;
                }
            }
            public float getArea(){
                return pi *  ( radius * radius );
            }
            public void setDiameter(int m){
                if (m<=0){
                    System.out.println("Please enter positive integer");
                }
                else {
                    radius = m ;
                }
            }
            public float getDiameter(){
                return 2*radius;
            }
}

class Students {
    private int rollNo ;
    private String name ;
    public Students(int no , String nameOfStudents){    // Called a Contruction Method
        rollNo = no ;
        name = nameOfStudents;
    }
    public int getRollNo(){                    // getters
        return rollNo ;
    }
    public String getName(){                    // getters
        return name ;
    }
    public void display(){
        System.out.println("ID is : " + getRollNo());
        System.out.println("Name is : " + getName());
    }
}


//   Problem

class  Cylinder{
    public int radius ;
    public int height ;
    final float pi = 3.14159f ;
    public Cylinder(int radius, int height){  // Constructor
        this.radius = radius;
        this.height = height ;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

   public void setRadius(int radius) {
        this.radius = radius;
    }
    public float surfaceArea(){
        return 2*pi*getRadius()*getHeight() + 2*pi*getRadius()*getRadius() ;
    }
    public float volumeOfCylinder(){
        return pi*getRadius()*getRadius()*getHeight();
    }
    public void display (){
        System.out.println("Surface area is : " + surfaceArea());
        System.out.println("Volume of cylinder : " + volumeOfCylinder());
    }
}




public class CONSTRUCTOR{
    public static void main(String[] args) {
         // Types of Access Modifiers in arrayList                // Apply condition in setter
             // Public                                           // Getters ==> Returns the value
            // Private                                          // Setters ==> Set / Update the value
           // default --> By default
          // protected                      // REMEMBER ==> These are all  keywords except  default
        Scanner sc = new Scanner(System.in);

//        circle value = new circle();
//        value.setArea(sc.nextInt());
//        System.out.println("The area of circle  is :  " + value.getArea());
//        value.setDiameter(sc.nextInt());
//        System.out.println("The diameter of circle of " + " is : " + value.getDiameter());

        // Constructions in arrayList
    /*  *
//      Students 1
       Students info = new Students( 2, "Khan " );
        System.out.println(info.getRoll_no());
        System.out.println(info.getName());
//        Students
        Students n = new Students(21, "noor");
        System.out.println(n.getRoll_no());
        System.out.println(n.getName());


//          Constructor as an input from the user


       System.out.println("Enter ID ");
       int id  = sc.nextInt();
        System.out.println("Enter name : ");
        String name = sc.nextLine();
        sc.nextLine();
        Students detail = new Students(id , name);
        detail.display();
        detail.getRollNo();               // Both are optional
        detail.getName();


//              Practice   { Problems }
// When using Constructor and getter
    int radius = sc.nextInt();
    int height = sc.nextInt();
        Cylinder calc = new Cylinder(radius,height);
    calc.display();
//    When using setter and getter
        Cylinder calc2 = new Cylinder(radius,height);
    calc2.radius = sc.nextInt();
    calc2.height = sc.nextInt();
    calc2.display();
    */
























    }
}
