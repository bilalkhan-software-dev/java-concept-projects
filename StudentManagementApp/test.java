package StudentManagementApp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class test {
    public static void main(String[] args) throws IOException {

        System.out.println("Welcome to the Student Management App ");
        BufferedReader takingUserInput = new BufferedReader(new InputStreamReader(System.in));


        while (true){
            System.out.println("1.Add Student ");
            System.out.println("2.Delete Student ");
            System.out.println("3.Display Students ");
            System.out.println("4.Update Student ");
            System.out.println("5.Exit ");
                int choice = Integer.parseInt(takingUserInput.readLine());
            if (choice==1){
                // Add student Using insert Queries
                System.out.println("Enter Student Id : ");
                int id  = Integer.parseInt(takingUserInput.readLine());
                System.out.println("Enter Student name : ");
                       String name = takingUserInput.readLine();
                System.out.println("Enter Student City : ");
                       String city = takingUserInput.readLine();
                System.out.println("Enter Student Phone Number : ");
                       String phoneNum = takingUserInput.readLine();
                System.out.println("Enter Student Email Id : ");
                       String emailId = takingUserInput.readLine();
                       Student st = new Student(name,city,emailId,phoneNum,id);
                boolean makeSure =  StudentDao.insertStudentToDataBase(st);
                if (makeSure){
                    System.out.println("The data is Added Successfully");
                }else {
                    System.out.println("Something Went Wrong ! ");
                }
//                System.out.println(st);

            } else if (choice==2) {
                // Delete Student using delete queries
                System.out.println("Enter the Student ID that won't to delete");
                int id = Integer.parseInt(takingUserInput.readLine());
                boolean check = StudentDao.deleteDataOfStudent(id);
                if (check){
                    System.out.println("The Student "+ id + " is deleted successfully ");

                    System.out.println("Something Went Wrong ! ");
                }
            } else if (choice==3) {
                StudentDao.readDataFromDataBase();
            } else if (choice==4) {
                // Update student using update queries
                System.out.println("Enter the Id You want to Update His email and Phone Number ");

                int id = Integer.parseInt(takingUserInput.readLine());
                System.out.println("Enter the email : ");
                 String email = takingUserInput.readLine();
                System.out.println("Enter the Phone Number : ");
                 String phoneNum = takingUserInput.readLine();
                Student st = new Student(email,phoneNum,id);
              boolean ans = StudentDao.updateDataFromDataBase(st);

              if (ans){
                  System.out.println("The Student data is Updated Successfully");
              } else {
                  System.out.println("Something Went Wrong .. The Data is not Updated ");
              }

            } else if (choice == 5) {
                break;
            }else {
                System.out.println("Enter Valid input");
            }

        } // loop ends here

        System.out.println("Thanks for using Student Management App");
    }
}
