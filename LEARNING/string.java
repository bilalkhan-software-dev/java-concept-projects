package LEARNING;

import java.util.Scanner;

public class string {
    public static void main(String[] args) {

      //  -->   String
        Scanner sc = new Scanner(System.in);
         String name =  sc.nextLine();
         // Basic Concepts String method
         String i = " Bilal_Khan:1";

      // 1 -->   	Returns the length of String name. (13 in this case)
               System.out.println(i.length());

      // 2 -->    Converts all the characters of the string to the lower case letters.
               System.out.println(i.toLowerCase( ));

      // 3 -->    Converts all the characters of the string to the upper case letters.
               System.out.println(i.toUpperCase());

      // 4 -->    	Returns a new String after removing all the leading and trailing spaces from the original string.
                System.out.println(i.trim());

      // 5 --> space not remove
                String nonTrimmedString = "   Bilal Khan    " ;
                System.out.println(nonTrimmedString);

      // 6 --> Returns a substring from start to the end. Substring(10) returns “:1”. [Note that indexing starts from 0]
               System.out.println(i.substring(10) );
      //   --> 	Returns a substring from the start index to the end index. The start index is included, and the end is excluded.
               System.out.println(i.substring(1,11));

      // 7 --> replacing alphabets
                System.out.println(i.replace('B','H'));

      // 8 --> Returns true if the name starts with the string “B”. (True in this case)
                System.out.println(i.startsWith("B"));

      // 9 --> Returns true if the name ands with the string “:1”. (True in this case)
                System.out.println(i.endsWith(":1"));

      // 10--> 	Returns the character at a given index position. (K in this case)
                System.out.println(i.charAt(6));

      // 11--> 	Returns the index of the first occurrence of the specified character in the given string.
                System.out.println(i.indexOf("K"));

      // 12-->
                System.out.println(i.indexOf("n", 9));

      // 13-->   	Returns the last index of the specified character from the given string. (10 in this case)
                System.out.println(i.lastIndexOf("Khan", 10));

      // 14-->Returns true if the given string is equal to “Bilal_Khan:1” false otherwise [Case sensitive]
                System.out.println(i.equals("Bilal_Khan:1"));

      // 15--> Returns true if two strings are equal, ignoring the case of characters.
                 System.out.println(name.equalsIgnoreCase("Bilal_Khan:1"));



             //   ==> Practice Set of String method
        /*

        // -->  1 CONVERT LETTER INTO LOWER CASE AND UPPERCASE
                  System.out.println(name.toLowerCase());
                  System.out.println(name.toUpperCase());

        // -->  2 replacing
            String op = "Hello : <|name|> , Hi  " ;
               System.out.println(op.replace("<|name|>", "Bilal"));
               System.out.println(name.indexOf(" "));
               System.out.println(name.lastIndexOf("Khan" , 19));

         */







    }
}
