import java.util.*;

public class StudentManagementSystem {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
                
        StudentManagement sm = new StudentManagement();
        
        sm.addStudent("John", 101, 20, "9876543210", "New York", "john@example.com");
        sm.addStudent("Jane", 102, 21, "9871234567", "California", "jane@example.com");
        sm.addStudent("Peter", 103, 22, "9879879876", "Texas", "peter@example.com");
        
        int choice;


        do{
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sm.AddStudent();
                    break;
                case 2:
                    sm.ViewStudents();
                    break;
                case 3:
                    sm.SearchStudent();
                    break;        
                case 4:
                    sm.UpdateStudent();
                    break;
                case 5:
                    sm.DeleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;    
                default:
                    System.out.println("Invalid Choice!");
            }
        }while (choice!=6);
        sc.close();
    }
}
