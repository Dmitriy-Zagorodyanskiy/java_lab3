package lab3.Zagorodyanskiy;
import java.io.*;
import java.util.*;

public class main {
    public static void main(String[] args) {
        MyList students = new MyList();
        
        // Читання файлу
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    students.add(new Student(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        
        // 1. Сортування за прізвищем і ім'ям (natural ordering)
        Collections.sort(students);
        System.out.println("=== Sorted by Name ===");
        for (Student s : students) {
            System.out.println(s);
        }
        
        // 2. Сортування по даті вступу
        Collections.sort(students, new Student.EnrollmentDateComparator());
        System.out.println("\n=== Sorted by Enrollment Date ===");
        for (Student s : students) {
            System.out.println(s);
        }
        
        // 3. Сортування по оцінці (від більшої до меншої)
        Collections.sort(students, new Student.JavaGradeComparator());
        System.out.println("\n=== Sorted by Java Grade (descending) ===");
        for (Student s : students) {
            System.out.println(s);
        }
        
        // 4. Обхід у зворотному порядку
        System.out.println("\n=== Reverse Order ===");
        for (Student s : students.reverseIterable()) {
            System.out.println(s);
        }
        
        // 5. Обхід у випадковому порядку
        System.out.println("\n=== Random Order ===");
        for (Student s : students.randomIterable()) {
            System.out.println(s);
        }
        
        // 6. Демонстрація стандартного ітератора
        System.out.println("\n=== Standard Iterator (forward) ===");
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}