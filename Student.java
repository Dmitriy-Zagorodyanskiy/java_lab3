package lab3.Zagorodyanskiy;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Objects;

public class Student implements Comparable<Student>, Cloneable {

    private String firstName;
    private String lastName;
    private int course;
    private String group;
    private String phone;
    private LocalDate enrollmentDate;
    private int javaGrade;

    public Student(String csvLine) {
        String[] parts = csvLine.split(";");
        if (parts.length < 7) {
            throw new IllegalArgumentException("Invalid CSV line: " + csvLine);
        }
        this.firstName = parts[0];
        this.lastName = parts[1];
        this.course = Integer.parseInt(parts[2]);
        this.group = parts[3];
        this.phone = parts[4];
        this.enrollmentDate = LocalDate.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        this.javaGrade = Integer.parseInt(parts[6]);
    }

    @Override
    public int compareTo(Student other) {
        int last = this.lastName.compareToIgnoreCase(other.lastName);
        if (last != 0) return last;
        return this.firstName.compareToIgnoreCase(other.firstName);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;

        Student other = (Student) obj;
        return course == other.course &&
                javaGrade == other.javaGrade &&
                Objects.equals(firstName, other.firstName) &&
                Objects.equals(lastName, other.lastName) &&
                Objects.equals(group, other.group) &&
                Objects.equals(phone, other.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, course, group, phone, javaGrade);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName +
                ", course=" + course +
                ", group=" + group +
                ", phone=" + phone +
                ", grade=" + javaGrade +
                ", enrollmentDate=" + enrollmentDate;
    }

    @Override
    public Student clone() {
        try {
            return (Student) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    public static class EnrollmentDateComparator implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            return s1.enrollmentDate.compareTo(s2.enrollmentDate);
        }
    }

    public static class JavaGradeComparator implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            return Integer.compare(s2.javaGrade, s1.javaGrade); // від більшої до меншої
        }
    }
}
