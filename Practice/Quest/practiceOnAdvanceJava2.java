package Practice.Quest;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class practiceOnAdvanceJava2 {
    public static void main(String[] args) throws IOException {
//        Question 4: Write a arrayList program to generate a
//        multiplication table of a given number and write it to a file.

        int n=9;
        String table = "" ;
        for (int i=1; i<=10; i++){
            table+=n  + " X " +  i + " = " + (n*i);
            table += "\n";
        }
        try {
            FileWriter tableShow = new FileWriter("Multiplication Of 9.txt");
            tableShow.write(table);
            tableShow.close();
        }catch (IOException e){
            e.printStackTrace();
        }

        File myFile =  new File("Multiplication Of Table.txt");

        if (myFile.delete()) {
            System.out.println("i Have deleted ");
        }
        else {
            System.out.println("Error");
        }
    }
}
