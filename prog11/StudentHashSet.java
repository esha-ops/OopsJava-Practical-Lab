/* Question 11
A university is building a basic application to manage a list of student names. Develop a Java program using the HashSet collection to meet the following requirements:
1.	Student names must be added dynamically as they are entered.
2.	The system should automatically prevent duplicate entries.
3.	All student names should be displayed using an Iterator. 
4.	The application should provide an option for the user to remove a specific name from the list.
*/


import java.util.*;

public class StudentHashSet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<String> students = new HashSet<>();

        int choice;

        do {
            System.out.println("\n1. Add student");
            System.out.println("2. Display students");
            System.out.println("3. Remove student");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    if (students.add(name))
                        System.out.println("Student added");
                    else
                        System.out.println("Duplicate name not allowed");
                    break;

                case 2:
                    System.out.println("Student Names:");

                    Iterator<String> it = students.iterator();

                    while (it.hasNext()) {
                        System.out.println(it.next());
                    }
                    break;

                case 3:
                    System.out.print("Enter name to remove: ");
                    String removeName = sc.nextLine();

                    if (students.remove(removeName))
                        System.out.println("Student removed");
                    else
                        System.out.println("Student not found");
                    break;

                case 4:
                    System.out.println("Exiting program");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
