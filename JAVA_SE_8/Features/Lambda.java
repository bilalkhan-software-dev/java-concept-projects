package JAVA_SE_8.Features;

import javax.swing.*;

@FunctionalInterface
interface Hel{
    public void operator(int a, int b);
}

@FunctionalInterface
interface string {
   public int   name(String nameOfLength);
}



public class Lambda {
    public static void main(String[] args) {
      Hel sum = (a,b) -> System.out.println("The addition is : " + (a+b));
      sum.operator(12,43);
      Hel mul = (a,b) -> System.out.println(" The multiple is : "  +(a*b));
      mul.operator(1000,123);
      Hel ano = new Hel() {
          @Override
          public void operator(int a, int b) {
                    a=1;
                    b=100;
              System.out.println("Using Anonymous Class : " +(a+b));
          }
      }; ano.operator(12,14); // This value can be @override


//        Create Thread using lambda
        Runnable a = ()->{
                for (int i=0; i<10; i++){
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Hello !  ");
                }
        };
        Thread a1 = new Thread(a);
        a1.start();

       string len = str -> str.length();
        System.out.println(len.name("Bilal"));





    }
}
