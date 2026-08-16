package LEARNING;

import java.util.Scanner;

//Create a class circle and use inheritance to create another class cylinder from it
class Round{
    public int radius ;
    Round(){
        System.out.println("This is constructor ");
    }
    Round (int r){ // works as a setter
        this.radius = r ;
    }
    public float rad (){
     return (float)   Math.PI * this.radius * this.radius;
    }
}
class cylin extends Round{
    public int height;
    cylin(){
        System.out.println("This is cylinder constructor ");
    }
    cylin(int r ,int h){
        super(r);
        this.height = h;
    }
    public float volume(){
       return (float) (Math.PI * this.radius * this.radius * this.height);

    }
}
//Create a class rectangle and use inheritance to create another class cuboid
// , try to keep it as close to the real-world scenario as possible
class rect{
    public int length;
    public int width;
    rect(){
        System.out.println("This is rectangle constructor ");
    }
    public rect(int width, int length) {
        this.width = width;
        this.length = length;
    }
    public int  areaRectangle(){
        return this.length * this.width;
    }
}
class cuboid extends rect{
    public int length ;
    public int width;
    public int height;

    cuboid(int width, int length,  int height) {
        super(width, length);
        this.length = length;
        this.width = width;
        this.height = height;
    }
    public int volumeOfCuboid(){
        return this.height * this.length * this.width;
    }
}
public class inheritanceProblems {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        { PROBLEM }
//    Create a class circle and use inheritance to create another class cylinder from it
        System.out.print("Enter radius for area id circle :");
        var rad = input.nextInt();
        Round objC = new Round(rad);
          System.out.println(objC.rad());
          System.out.println("Enter radius for area of cylinder :");
    int radius  = input.nextInt();
          System.out.println("Enter height of circle for area of cylinder");
    int height = input.nextInt();
        cylin c = new cylin(radius, height);
          System.out.println(c.volume());


//                  { PROBLEM }
//        Create a class rectangle and use inheritance to create another class cuboid
//       , try to keep it as close to the real-world scenario as possible

        rect rect1 = new rect(1,4);
        System.out.println(rect1.areaRectangle());
        cuboid c2 = new cuboid(8,8,8);
        System.out.println(c2.volumeOfCuboid());


    }
}
