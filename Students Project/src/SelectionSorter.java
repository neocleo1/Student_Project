// SelectionSorter.java
// Contains the custom selection sort method for sorting an ArrayList of Student objects
// Uses a Comparator so it can sort by any field

import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSorter {

    // Selection sort implementation
    // Finds the smallest element in the remaining unsorted portion
    // and swaps it into the correct position
    public static void selectionSort(ArrayList<Student> students, Comparator<Student> comparator) {
        int n = students.size();

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(students.get(j), students.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            // Swap the found minimum with the element at position i
            Student temp = students.get(minIndex);
            students.set(minIndex, students.get(i));
            students.set(i, temp);
        }
    }
}
