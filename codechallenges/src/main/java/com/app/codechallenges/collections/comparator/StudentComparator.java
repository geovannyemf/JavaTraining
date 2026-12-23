package com.app.codechallenges.collections.comparator;

import java.io.*;
import java.util.*;

/**
 * Represents a student with ID, first name, and CGPA.
 */
class Student{
    public int id;
    public String firstName;
    public float cgpa;
    public Student(int id, String firstName, float cgpa) {
        this.id=id;
        this.firstName=firstName;
        this.cgpa=cgpa;
    }
}

/**
 * Student Sorting Challenge
 * 
 * Sort students by:
 * 1. CGPA (decreasing order)
 * 2. If CGPA is equal, sort by first name (alphabetically)
 * 3. If names are equal, sort by ID (ascending order)
 * 
 * Input Format:
 * - Line 1: n (number of students)
 * - Next n lines: ID FirstName CGPA
 * 
 * Output: First names of students in sorted order, one per line
 */
public class StudentComparator {

    /**
     * Comparator for sorting students by CGPA (decreasing), first name (alphabetic), and ID (ascending).
     * 
     * @return Comparator that implements the three-level sorting criteria
     */
    public static Comparator<Student> getStudentComparator() {
        return (a, b) -> {
            // Compare by CGPA in decreasing order
            if (a.cgpa != b.cgpa) {
                return Float.compare(b.cgpa, a.cgpa);
            }
            // If CGPA is equal, compare by first name alphabetically
            int nameComparison = a.firstName.compareTo(b.firstName);
            if (nameComparison != 0) {
                return nameComparison;
            }
            // If names are equal, compare by ID in ascending order
            return Integer.compare(a.id, b.id);
        };
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        List<Student> lsStudents = new ArrayList<>();
        for(int i = 0; i < n; i++){
            String elements []= br.readLine().split(" ");
            lsStudents.add(new Student(Integer.parseInt(elements[0]), elements[1], Float.parseFloat(elements[2])));
        }
        lsStudents.sort(getStudentComparator());       
        lsStudents.forEach(s-> System.out.println(s.firstName));
    }
}