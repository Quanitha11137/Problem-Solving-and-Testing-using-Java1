import java.util.*;

class Student {
    int id;
    String fname;
    double cgpa;

    Student(int id, String fname, double cgpa) {
        this.id = id;
        this.fname = fname;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public String getFname() {
        return fname;
    }

    public double getCgpa() {
        return cgpa;
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String fname = sc.next();
            double cgpa = sc.nextDouble();
            students.add(new Student(id, fname, cgpa));
        }

        students.sort(
                Comparator.comparingDouble(Student::getCgpa).reversed()
                        .thenComparing(Student::getFname)
                        .thenComparingInt(Student::getId)
        );

        for (Student s : students) {
            System.out.println(s.getFname());
        }

        sc.close();
    }
}
