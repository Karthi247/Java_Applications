
public class Student {
    private String Name;
    private int RollNo;
    private int Age;
    private String PhoneNo;
    private String Place;
    private String Email;

    
    public Student(String Name, int RollNo, int Age, String PhoneNo, String Place, String Email) {
        this.Name = Name;
        this.RollNo = RollNo;
        this.Age = Age;
        this.PhoneNo = PhoneNo;
        this.Place = Place;
        this.Email = Email;
    }


    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }
    public int getRollNo() {
        return RollNo;
    }
    public void setRollNo(int rollNo) {
        RollNo = rollNo;
    }
    public int getAge() {
        return Age;
    }
    public void setAge(int age) {
        Age = age;
    }
    public String getPhoneNo() {
        return PhoneNo;
    }
    public void setPhoneNo(String phoneNo) {
        PhoneNo = phoneNo;
    }
    public String getPlace() {
        return Place;
    }
    public void setPlace(String place) {
        Place = place;
    }
    public String getEmail() {
        return Email;
    }
    public void setEmail(String email) {
        Email = email;
    }


    public void DisplayStudentInfo(){
        System.out.println("Student Name : "+Name+"\nStudent RollNo : "+RollNo+"\nStudent Age : "+Age+"\nStudent PhoneNo : "+PhoneNo+"\nStudent Place : "+Place+"\nStudent Email : "+Email);
        System.out.println("----------------------------");
    }
}
