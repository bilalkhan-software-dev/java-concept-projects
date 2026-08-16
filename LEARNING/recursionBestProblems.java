package LEARNING;

import java.util.HashSet;
import java.util.Scanner;


public class recursionBestProblems {

    public static void towerHanoi(int n, String source, String helper, String destination) {
        if (n == 1) {
            System.out.println("Transfer disk " + n + " From " + source + " to " + destination);
            return;
        }

        towerHanoi(n - 1, source, destination, helper);
        System.out.println("Transfer disk " + n + " From " + source + " to " + destination);
        towerHanoi(n - 1, helper, source, destination);
    }
    public static String reverseString(String str){
        if (str.length()==1) {
//            System.out.print(str.charAt(index));
            return str;
        }
       char currentChar = str.charAt(0);
        String nextString = reverseString(str.substring(1));
        return   nextString  + currentChar;
    }

    public static int first = -1;
    public static int last =  -1;
    public static void findFirstAndLastOccurance(String str, char element, int index ){
        if (index==str.length()){
            System.out.println("First occurance : " + first);
            System.out.println("Last occurance : " + last);
            return;
        }
        char currentChar = str.charAt(index);
        if (currentChar == element) {   // 2nd method if(str.charAt(index) == element )
            if (first == -1) {
                first = index;
            }
         else  {
            last = index;
            }
        }
         findFirstAndLastOccurance(str,element , index+1);
    }

   public static void isSorted (int [] n, int index ) {
            if (index == n.length-1){   // base condition
                System.out.println("This array is sorted ");
                return ;
            }

       if (n[index] < n[index + 1]) {
           // array is sorted till now
                   isSorted(n, index + 1);
                   return;

       }
       else {
           System.out.println("This array is not sorted");
           return;
       }
   }

   public static void movValues (String str, int index, int count, String newString, char element){
        // Base condition
       if (index == str.length()) {
           for (int i = 0; i < count; i++) {
               newString += element;
           }
               System.out.println(newString);
               return;

       }
        char value = str.charAt(index);
        if (value==element){
            count++;
            movValues(str,index+1,count,  newString, element);
        }
        else {
            newString += value;
            movValues(str, index+1, count, newString, element );
            return;
        }
   }

   public static boolean [] map = new boolean[26];
   public static void removeDuplicateString (String str, int index, String newString){
        // Base condition
       if (index==str.length()){
           System.out.println(newString);
           return;
       }
       char currentChar  =  str.charAt(index);
       if (map[currentChar - 'a'] ){
           removeDuplicateString(str, index+1, newString);
       }
       else {
           newString += currentChar;
           map[currentChar-'a'] = true;
           removeDuplicateString(str,index+1, newString);
       }
   }

    public static void subSequencesOfString (String str, int index, String newString){
        // Base condition
        if (index == str.length()) {
            System.out.println(newString);
            return;
        }
        char currentChar = str.charAt(index);
        // yes
        subSequencesOfString(str, index+1, newString+currentChar);
        //  not
        subSequencesOfString(str, index+1, newString);
    }

    public static void uniqueSubSequences(String str, int index, String newString, HashSet<String> set){
        // Base Condition
        if (index == str.length()) {
            if (set.contains(newString)) {   // Hashset for unique value
                return;
            }
            else{
                set.add(newString);
                System.out.println(newString);
                return;
            }
        }
        char currentChar = str.charAt(index);
        // if choose
        uniqueSubSequences(str, index+1, newString+currentChar, set);
        // if  not choose
        uniqueSubSequences(str, index+1, newString, set);
    }

    public static String [] key  = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz" };
    public static void keypadCombination (String str, int index, String combination){
//            Base Condition
        if (index == str.length()){
            System.out.println(combination);
            return;
        }

        char currentChar = str.charAt(index);

        String mapping = key[currentChar-'0'];
        for (int i=0; i<mapping.length(); i++){
            keypadCombination(str, index+1, combination + mapping.charAt(i));
        }
    }

    public static  void main (String [] args  ){
        Scanner sc = new Scanner(System.in);

//                                           {  PROBLEM  }
//        System.out.println("\tProblem # 1 --> Tower of Hanoi ");
//        System.out.print("Enter disk stack size so it will be arrange for you tower of hanoi : ");
//        int n4 = sc.nextInt();
//       towerHanoi(n4, "S" , "H" , "D");

//                                          {  PROBLEM  }
//        System.out.println("Reverse a String ");
//        System.out.println("Enter a String ");
//        String str2 = sc.nextLine();
//        System.out.println(reverseString(str2));

//                                         {  PROBLEM  }
//        System.out.println("Find first and last occurance of the String ");
//        System.out.println("Entre a String ");
//        String at = sc.nextLine();
//        System.out.println("Enter a single character ");
//        char el = sc.next().trim().charAt(0);
//        findFirstAndLastOccurance(at, el, 0); // Taking char input from the user
//        System.out.println("Your total character length is " + at.length());
//        System.out.println("First occurance : " + first);
//        System.out.println("Last occurance  : " + last );



//                                          { PROBLEM }
//        System.out.println("Array is sorted or not !  --> sorted means in correct sequences ");
//        int index = sc.nextInt();
//        System.out.println("Enter range of your array");
//        int [] n = new int[index];
//        System.out.println("Enter your numbers ");
//        for (int i=0; i<index; i++){
//            n[i] = sc.nextInt();
//        }
//        isSorted(n , 0);

//                                          { PROBLEM }
//        System.out.println("Move value to the end");
//        System.out.println("Enter sentences than contain duplicate letter ");
//        String str1 = sc.nextLine();
//        System.out.println("Which character did you want to move to the end ");
//        char element = sc.next().trim().charAt(0);
//        movValues(str1,0,0,"", element);

//                                         {  PROBLEM  }
//        System.out.println("Removing duplicate value in a String ");
//        String s = sc.nextLine();
//        removeDuplicateString(s, 0, "");

//                                       { PROBLEM }
        System.out.println("Subsequence of character in a String ");
         String s1 = sc.nextLine();
         System.out.println("Your subsequences character " );
         subSequencesOfString(s1, 0, "");
//                                       [ PROBLEM ]
        System.out.println("Unique subsequences arrange all similar value in unique way");
        String str = sc.nextLine();
        HashSet<String> set = new HashSet<>();
        System.out.println("Unique sequences is below ");
        uniqueSubSequences(str, 0, "", set);

//        { PROBLEM }
        System.out.println("Keypad combination");
        String r = sc.nextLine();
        keypadCombination(r, 0,"");

        sc.close();



    }
}
