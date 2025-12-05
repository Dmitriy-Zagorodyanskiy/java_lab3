package lab3.Zagorodyanskiy;

import java.io.*;
import java.util.*;

public class Application {
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("ДЕМОНСТРАЦІЯ ВСІХ СТВОРЕНИХ КЛАСІВ");
        System.out.println("=".repeat(80));
        
        // ==================== 1. СТВОРЕННЯ ArrayList<Student> ====================
        System.out.println("\n1. СТВОРЕННЯ ArrayList<Student> З ФАЙЛУ");
        System.out.println("-".repeat(80));
        
        ArrayList<Student> studentList = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    try {
                        studentList.add(new Student(line));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Помилка в рядку: " + line + " - " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
            return;
        }
        
        System.out.println("Завантажено " + studentList.size() + " студентів:");
        for (Student s : studentList) {
            System.out.println(s);
        }
        
        // ==================== 2. СТВОРЕННЯ HashSet ====================
        System.out.println("\n\n2. СТВОРЕННЯ HashSet<Student> НА ОСНОВІ ArrayList");
        System.out.println("-".repeat(80));
        
        HashSet<Student> studentHashSet = new HashSet<>(studentList);
        System.out.println("HashSet містить " + studentHashSet.size() + " унікальних студентів:");
        for (Student s : studentHashSet) {
            System.out.println(s);
        }
        
        // ==================== 3. КЛОНУВАННЯ ПЕРШОГО ЕЛЕМЕНТА ====================
        System.out.println("\n\n3. КЛОНУВАННЯ ПЕРШОГО ЕЛЕМЕНТА ТА ДОДАВАННЯ В HashSet");
        System.out.println("-".repeat(80));
        
        if (!studentHashSet.isEmpty()) {
            Student firstStudent = studentHashSet.iterator().next();
            System.out.println("Перший елемент: " + firstStudent);
            
            Student clonedStudent = firstStudent.clone();
            System.out.println("Клонований елемент: " + clonedStudent);
            
            boolean added = studentHashSet.add(clonedStudent);
            System.out.println("Клон додано до HashSet: " + added + " (false, бо це дублікат)");
            System.out.println("Розмір HashSet після додавання клону: " + studentHashSet.size());
            
            System.out.println("\nHashSet після спроби додавання клону:");
            for (Student s : studentHashSet) {
                System.out.println(s);
            }
        }
        
        // ==================== 4. TreeSet З ПРИРОДНІМ ПОРЯДКОМ ====================
        System.out.println("\n\n4. TreeSet З ПРИРОДНІМ ПОРЯДКОМ (за прізвищем та ім'ям)");
        System.out.println("-".repeat(80));
        
        TreeSet<Student> treeSetNatural = new TreeSet<>(studentList);
        System.out.println("TreeSet (natural order) містить " + treeSetNatural.size() + " студентів:");
        for (Student s : treeSetNatural) {
            System.out.println(s);
        }
        
        // ==================== 5. TreeSet З КОМПАРАТОРОМ ПО ДАТІ ВСТУПУ ====================
        System.out.println("\n\n5. TreeSet З КОМПАРАТОРОМ (за датою вступу)");
        System.out.println("-".repeat(80));
        
        TreeSet<Student> treeSetByDate = new TreeSet<>(new Student.EnrollmentDateComparator());
        treeSetByDate.addAll(studentList);
        System.out.println("TreeSet (by enrollment date) містить " + treeSetByDate.size() + " студентів:");
        for (Student s : treeSetByDate) {
            System.out.println(s);
        }
        
        // ==================== 6. TreeSet З КОМПАРАТОРОМ ПО ОЦІНЦІ ====================
        System.out.println("\n\n6. TreeSet З КОМПАРАТОРОМ (за оцінкою, від більшої до меншої)");
        System.out.println("-".repeat(80));
        
        TreeSet<Student> treeSetByGrade = new TreeSet<>(new Student.JavaGradeComparator());
        treeSetByGrade.addAll(studentList);
        System.out.println("TreeSet (by Java grade) містить " + treeSetByGrade.size() + " студентів:");
        for (Student s : treeSetByGrade) {
            System.out.println(s);
        }
        
        // ==================== 7. MyList З РІЗНИМИ ІТЕРАТОРАМИ ====================
        System.out.println("\n\n7. MyList З РІЗНИМИ ІТЕРАТОРАМИ");
        System.out.println("-".repeat(80));
        
        MyList myList = new MyList(studentList);
        System.out.println("MyList містить " + myList.size() + " студентів");
        
        // 7.1 Стандартний ітератор (прямий порядок)
        System.out.println("\n7.1 СТАНДАРТНИЙ ІТЕРАТОР (прямий порядок):");
        System.out.println("-".repeat(40));
        for (Student s : myList) {
            System.out.println(s);
        }
        
        // 7.2 Зворотний ітератор
        System.out.println("\n7.2 ЗВОРОТНИЙ ІТЕРАТОР:");
        System.out.println("-".repeat(40));
        for (Student s : myList.reverseIterable()) {
            System.out.println(s);
        }
        
        // 7.3 Випадковий ітератор (перший раз)
        System.out.println("\n7.3 ВИПАДКОВИЙ ІТЕРАТОР (перший виклик):");
        System.out.println("-".repeat(40));
        for (Student s : myList.randomIterable()) {
            System.out.println(s);
        }
        
        // 7.4 Випадковий ітератор (другий раз - інший порядок)
        System.out.println("\n7.4 ВИПАДКОВИЙ ІТЕРАТОР (другий виклик - інший порядок):");
        System.out.println("-".repeat(40));
        for (Student s : myList.randomIterable()) {
            System.out.println(s);
        }
        
        // ==================== 8. ПІДСУМОК ====================
        System.out.println("\n\n" + "=".repeat(80));
        System.out.println("ПІДСУМОК");
        System.out.println("=".repeat(80));
        System.out.println("✓ ArrayList створено та заповнено з файлу");
        System.out.println("✓ HashSet створено (унікальні елементи)");
        System.out.println("✓ Клонування першого елемента продемонстровано");
        System.out.println("✓ TreeSet з природнім порядком (Comparable)");
        System.out.println("✓ TreeSet з EnrollmentDateComparator");
        System.out.println("✓ TreeSet з JavaGradeComparator");
        System.out.println("✓ MyList з трьома типами ітераторів:");
        System.out.println("  - Стандартний (прямий)");
        System.out.println("  - Зворотний (reverseIterable)");
        System.out.println("  - Випадковий (randomIterable)");
        System.out.println("=".repeat(80));
    }
}