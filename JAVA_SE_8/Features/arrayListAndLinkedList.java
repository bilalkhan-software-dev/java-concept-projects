package JAVA_SE_8.Features;

import java.util.LinkedList;

public class arrayListAndLinkedList {
    public static void main(String[] args) {
//          Array list
    /*    ArrayList<Integer> arr = new ArrayList<>() ;
        ArrayList<Integer> arr2 = new ArrayList<>();
        arr2.add(10);
        arr2.add(20);
        arr2.add(30);
        arr2.add(40);
        arr2.add(50);
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
//        Appends means " add " the specified element to the end of this list.
//        arr.add(4,-5);
//
//        add 2nd array element to first array
//        arr.addAll(arr2);

//        removing array
//        arr.clear();

//        Adds an element as the first element of this collection (optional operation).
//        arr.addFirst(0);

//        Adds an element as the last element of this collection (optional operation).
//        arr.addLast(100);

//        Returns true if this list contains the specified element.
//        System.out.println(arr.contains(3));

//        Returns a shallow copy of this ArrayList instance with these parameters  []
//        System.out.println(arr.clone());

//        Increases the capacity of this ArrayList instance, if necessary, to ensure
//        that it can hold at least the number of elements specified by the minimum capacity argument.
//        arr.ensureCapacity(20);

//      Removes the element at the specified position in this list.
//        arr.remove(4);

//      Removes and returns the first element of this collection (optional operation).
//        arr.removeFirst();

//     Removes and returns the last element of this collection (optional operation).
//        arr.removeLast();

//      Replaces the element at the specified position in
//      this list with the specified element
//        arr.set(2, -3);

        for (int i=0; i<arr.size(); i++){
            System.out.print(arr.get(i));
            System.out.print(", \n");
        }*/

//        Arrays using String data type
//        Returns an array containing all the elements in
//        this list in proper sequence (from first to last element) ***.toArray()
    /*    ArrayList <String> str = new ArrayList<>();
        str.add("Bilal");
        str.add("Khan");
        str.add("Future developer");
        String [] st = str.toArray(new String[0]);
        for (String element : st){
            System.out.println("Printing Array String : " + element);
        }
        Object [] ar = str.toArray();
        for (Object element : ar){
            System.out.println("Printing an ArrayList of String using object method : " + element);
        }
        */

//        Take arrayList an input from the user
//        1st Method
        /* *
        ArrayList <String> arrayString = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Type What you want in you array list  " + "\n type ' done '  if you entered ");
        while (true) {
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("done")) {
                break;
            }
            arrayString.add(input);
        }
        System.out.println("Your entered data is : ");
            for (int i=0; i< arrayString.size(); i++){
                System.out.print(arrayString.get(i));
                System.out.print(", ");
            }

//             2nd Method
        ArrayList<String> arrayList = new ArrayList<>();
        Scanner scanner =new Scanner(System.in);
        int count = 0;
        while (true) {
            System.out.print("Enter a string (" + (count + 1) + ") or 'exit' to stop: ");
            String userInput = scanner.nextLine();

            if (userInput.equalsIgnoreCase("exit")) {
                break;  // Exit the loop if the user types "exit"
            }

            arrayList.add(userInput);  // Add the input to the ArrayList
            count++;  // Keep track of the number of entered strings

            System.out.println("You have entered: " + arrayList);
        }
        scanner.close();  // Close the scanner     */

//        LinkedList

        LinkedList<String> l = new LinkedList<>();
        
    }
}



