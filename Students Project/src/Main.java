// Main.java
// Creates 10 Student objects, stores them in an ArrayList,
// and sorts them by name and by roll number using a custom selection sort

import java.util.ArrayList;
import java.util.Comparator;

// Comparator that sorts students alphabetically by name
class SortByName implements Comparator<Student> {
    public int compare(Student a, Student b) {
        return a.name.compareTo(b.name);
    }
}

// Comparator that sorts students numerically by roll number
class SortByRollNo implements Comparator<Student> {
    public int compare(Student a, Student b) {
        return a.rollno - b.rollno;
    }
}

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<Student>();

        // Add 10 student objects
        students.add(new Student(7,  "MarK Reed",    "104 Oak Street"));
        students.add(new Student(3,  "David Brown",    "208 Pine Avenue"));
        students.add(new Student(9,  "Tyler McCannon",    "85 Maple Drive"));
        students.add(new Student(1,  "Joe Carter",     "13 Elm Road"));
        students.add(new Student(5,  "Shaun Price",    "37 Cedar Lane"));
        students.add(new Student(10, "Bianca Teller",   "42 Birch Court"));
        students.add(new Student(2,  "Johnathan Scott",   "76 Walnut Blvd"));
        students.add(new Student(8,  "Layla Williams",   "129 Spruce Way"));
        students.add(new Student(4,  "Muhammad Hassan",    "125 Willow Path"));
        students.add(new Student(6,  "Benjamin Lee",   "75 Aspen Circle"));

        // Sort by name and display
        SelectionSorter.selectionSort(students, new SortByName());
        System.out.println("Sorted by Name:");
        System.out.println("--------------------------------------------------");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by roll number and display
        SelectionSorter.selectionSort(students, new SortByRollNo());
        System.out.println("\nSorted by Roll Number:");
        System.out.println("--------------------------------------------------");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
