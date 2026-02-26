import java.util.*;
import dao.StudentDAO;
import model.Student;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Course: ");
                    String course = sc.nextLine();

                    Student s = new Student(id, name, age, course);
                    if (dao.addStudent(s)) System.out.println("Added Successfully!");
                    else System.out.println("Failed!");
                    break;

                case 2:
                    System.out.print("Enter ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String uname = sc.nextLine();
                    System.out.print("New Age: ");
                    int uage = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Course: ");
                    String ucourse = sc.nextLine();

                    Student us = new Student(uid, uname, uage, ucourse);
                    if (dao.updateStudent(us)) System.out.println("Updated Successfully!");
                    else System.out.println("Failed!");
                    break;

                case 3:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();

                    if (dao.deleteStudent(did)) System.out.println("Deleted!");
                    else System.out.println("Failed!");
                    break;

                case 4:
                    System.out.print("Enter ID to Search: ");
                    int sid = sc.nextInt();

                    Student found = dao.getStudent(sid);
                    if (found != null) System.out.println(found);
                    else System.out.println("Student Not Found!");
                    break;

                case 5:
                    List<Student> list = dao.getAllStudents();
                    for (Student st : list)
                        System.out.println(st);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}


// java -cp "lib/mysql-connector-j-9.6.0.jar:src" Main