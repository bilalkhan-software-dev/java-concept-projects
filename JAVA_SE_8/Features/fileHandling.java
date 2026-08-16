package JAVA_SE_8.Features;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.File ;
import java.util.Scanner;

public class fileHandling {
    public static void main(String[] args) throws IOException {
//        File myfile = new File("fileHandling.txt" );
//        myfile.createNewFile();
//    try {
//    FileWriter l = new FileWriter("fileHandling.txt");
//    l.write("MY name is khan");
//    l.close();
//    }
//    catch (Exception e){
//        System.out.println(e);
//        }

        File m = new File("l.txt");
        try {
            Scanner reader = new Scanner(m);
            while (reader.hasNextLine()) {
                String line  = reader.nextLine();
                System.out.println(line) ;
            }
            reader.close();
        }catch (FileNotFoundException e){
            System.out.println("Invalid location of .txt file ");
        }

        File l = new File("l.txt");

            if (l.delete()){
                System.out.println("I deleted the file : " + l.getName());
            }else {
                System.out.println("Some problem ");
            }

    }
}
