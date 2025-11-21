import java.util.ArrayList;
import java.util.Scanner;

public class Student {

    private int rollNo;
    private String name;
    private String course;

    public Student(int rollNo, String name, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Course: " + course;
    }
}

class StudentManagementSystem {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!\n");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available!\n");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }

    public Student searchStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                return s;
            }
        }
        return null;
    }

    public void updateStudent(int rollNo, String newName, String newCourse) {
        Student s = searchStudent(rollNo);
        if (s != null) {
            s.setName(newName);
            s.setCourse(newCourse);
            System.out.println("Student updated successfully!\n");
        } else {
            System.out.println("Student not found!\n");
        }
    }

    public void deleteStudent(int rollNo) {
        Student s = searchStudent(rollNo);
        if (s != null) {
            students.remove(s);
            System.out.println("Student deleted successfully!\n");
        } else {
            System.out.println("Student not found!\n");
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        while (true) {
            System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    sms.addStudent(new Student(roll, name, course));
                    break;

                case 2:
                    sms.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();
                    Student s = sms.searchStudent(searchRoll);

                    if (s != null) System.out.println(s);
                    else System.out.println("Student not found!");

                    System.out.println();
                    break;

                case 4:
                    System.out.print("Enter Roll No to update: ");
                    int uroll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    sms.updateStudent(uroll, newName, newCourse);
                    break;

                case 5:
                    System.out.print("Enter Roll No to delete: ");
                    int droll = sc.nextInt();
                    sms.deleteStudent(droll);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.\n");
            }
        }
    }
}


