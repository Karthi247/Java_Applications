import java.util.*;

public class StudentManagement {
    Scanner sc = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();


    public void addStudent(String name, int rollNo, int age, String phoneNo , String place, String email) {
        Student s = new Student(name, rollNo, age, phoneNo, place, email);
        students.add(s);
    }


    public void AddStudent() {
        System.out.println("\nEnter Name: ");
        String Name = sc.next();
        System.out.println("\nEnter RollNo: ");
        int RollNo = sc.nextInt();
        System.out.println("\nEnter Age: ");
        int Age = sc.nextInt();
        System.out.println("\nEnter PhoneNo: ");
        String PhoneNo = sc.next();
        System.out.println("\nEnter Place: ");
        String Place = sc.next();
        System.out.println("\nEnter Email: ");
        String Email = sc.next();
    
        boolean alreadyExists = false;
        for (Student st : students) {
            if (st.getRollNo() == (RollNo)) {
                alreadyExists = true;
                break; 
            }
        }
    
        if (alreadyExists) {
            System.out.println("\nStudent with that RollNo already exists.");
        } else {
            Student s = new Student(Name, RollNo, Age, PhoneNo, Place, Email);
            students.add(s);
            System.out.println("\nStudent added successfully!");
        }
    }

    public void ViewStudents() {
        if (students.isEmpty()) {
            System.out.println("\nStudent records are empty.");
        } else {
            System.out.println("\n--- Student Records ---");
            for (Student s : students) {
                s.DisplayStudentInfo(); 
            }
        }
    }

    public void UpdateStudent() {
        System.out.println("\n Enter RollNo to Update :");
        int UpdatedRollNo = sc.nextInt();
        sc.nextLine();

        boolean found = false;
        for (Student s : students){
            if(s.getRollNo() == UpdatedRollNo){
                found = true;

                System.out.println("\n Student Found. Enter Details ");

                System.out.println("\nEnter Name: ");
                String UpdateName = sc.next();
                System.out.println("\nEnter RollNo: ");
                int UpdateRollNo = sc.nextInt();
                System.out.println("\nEnter Age: ");
                int UpdateAge = sc.nextInt();
                System.out.println("\nEnter PhoneNo: ");
                String UpdatePhoneNo = sc.next();
                System.out.println("\nEnter Place: ");
                String UpdatePlace = sc.next();
                System.out.println("\nEnter Email: ");
                String UpdateEmail = sc.next();

                s.setName(UpdateName);
                s.setRollNo(UpdateRollNo);
                s.setAge(UpdateAge);
                s.setPhoneNo(UpdatePhoneNo);
                s.setPlace(UpdatePlace);
                s.setEmail(UpdateEmail);

                System.out.println("\n Student Details Are Updated ");

                s.DisplayStudentInfo();
            }
        }
        if(!found){
            System.out.println("\n Student Rollno Not Exists ");
        }
    }

    public void DeleteStudent() {
        System.out.println("\n Enter RollNo to Delete :");
        int DeleteRollNo = sc.nextInt();
        sc.nextLine();

        boolean found = false;
        Iterator <Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getRollNo() == DeleteRollNo){
                iterator.remove();
                found =true;
                System.out.println("\nStudent with RollNo " + DeleteRollNo + " has been successfully deleted.");

                s.DisplayStudentInfo();
                break;
            }    
        }
        if (!found){
            System.out.println("\n Student Records not found");
        }
    }

    public void SearchStudent() {
        System.out.println("\n Enter RollNo to Search :");
        int SearchRollNo = sc.nextInt();
        sc.nextLine();

        boolean found = false;
        for (Student s : students){
            if (s.getRollNo() == SearchRollNo){
                found = true;
                System.out.println("\n Searched Student Records ");
                s.DisplayStudentInfo();
            }
        }
        if (!found){
            System.out.println("\n Student RollNo is Not Found ");
        }
    }
}
