import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;
}

public class StudentRecordSystem {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice!= 5) {
            System.out.println("Student Record Management System ");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                Student s = new Student();
                System.out.print("Enter ID: ");
                s.id = sc.nextInt();
                sc.nextLine(); // clear buffer
                System.out.print("Enter Name: ");
                s.name = sc.nextLine();
                System.out.print("Enter Marks: ");
                s.marks = sc.nextDouble();
                students.add(s);
                System.out.println("Student added successfully!");
            }

            else if (choice == 2) {
                System.out.println("Student List");
                if (students.isEmpty()) {
                    System.out.println("No students found!");
                } else {
                    for (Student st : students) {
                        System.out.println("ID: " + st.id + ", Name: " + st.name + ", Marks: " + st.marks);
                    }
                }
            }

            else if (choice == 3) {
                System.out.print("Enter Student ID to update: ");
                int uid = sc.nextInt();
                boolean found = false;
                for (Student st : students) {
                    if (st.id == uid) {
                        sc.nextLine();
                        System.out.print("Enter new name: ");
                        st.name = sc.nextLine();
                        System.out.print("Enter new marks: ");
                        st.marks = sc.nextDouble();
                        System.out.println("Student updated successfully!");
                        found = true;
                        break;
                    }
                }
                if (!found)
                    System.out.println("Student not found!");
            }

            else if (choice == 4) {
                System.out.print("Enter Student ID to delete: ");
                int did = sc.nextInt();
                Student remove = null;
                for (Student st : students) {
                    if (st.id == did) {
                        remove = st;
                        break;
                    }
                }
                if (remove != null) {
                    students.remove(remove);
                    System.out.println("Student deleted successfully!");
                } else {
                    System.out.println("Student not found!");
                }
            }

            else if (choice == 5) {
                System.out.println("Exiting program... Bye!");
            }

            else {
                System.out.println("Invalid choice! Please try again.");
            }
        }

        sc.close();
    }

}
