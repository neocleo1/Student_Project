// Student.java
// Represents a student with a roll number, name, and address

public class Student {

    int rollno;
    String name;
    String address;

    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    public String toString() {
        return "Roll No: " + rollno + " | Name: " + name + " | Address: " + address;
    }
}
