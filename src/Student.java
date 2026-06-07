public class Student {

    private int    id;
    private String name;
    private String rollNumber;
    private String email;
    private double marks;
    private String phone;    // ← new field added

    // Constructor: id, name, rollNumber, email, marks, phone
    public Student(int id, String name, String rollNumber,
                   String email, double marks, String phone) {
        this.id         = id;
        this.name       = name;
        this.rollNumber = rollNumber;
        this.email      = email;
        this.marks      = marks;
        this.phone      = phone;
    }

    public int    getId()          { return id; }
    public String getName()        { return name; }
    public String getRollNumber()  { return rollNumber; }
    public String getEmail()        { return email; }
    public double getMarks()        { return marks; }
    public String getPhone()        { return phone; }  // ← new getter

    public void setName(String name)    { this.name  = name; }
    public void setMarks(double marks)  { this.marks = marks; }
    public void setPhone(String phone)  { this.phone = phone; }  // ← new setter

    public String toString() {
        return "ID: " + id + " | Name: " + name +
                " | Roll: " + rollNumber + " | Marks: " + marks;
    }

    public String getGrade() {
        if      (marks >= 90) return "A+";
        else if (marks >= 75) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 40) return "C";
        else                   return "Fail";
    }
}