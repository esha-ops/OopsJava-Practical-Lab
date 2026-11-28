/* Question 10
write a menu-driven Java program acting like a simple text processing helper.
The program should accept a main text and a keyword from the user and then allow the user to:
1.	View the character at a chosen position in the text,
2.	Compare the text and the keyword to check whether they match or which one comes first alphabetically,
3.	Search for the keyword in the text, show its first occurrence, and replace all occurrences with another word,
4.	Extract and display a portion of the text based on user-given start and end positions.
The menu should repeat until the user chooses to exit.
*/


import java.util.Scanner;

public class TextProcessor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter main text: ");
        String text = sc.nextLine();

        System.out.print("Enter keyword: ");
        String key = sc.nextLine();

        int choice;

        do {
            System.out.println("\n1. View character");
            System.out.println("2. Compare strings");
            System.out.println("3. Search and replace");
            System.out.println("4. Extract substring");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();

                    if (pos >= 0 && pos < text.length())
                        System.out.println("Character: " + text.charAt(pos));
                    else
                        System.out.println("Invalid position");
                    break;

                case 2:
                    int result = text.compareTo(key);

                    if (result == 0)
                        System.out.println("Both strings are equal");
                    else if (result < 0)
                        System.out.println("Main text comes first");
                    else
                        System.out.println("Keyword comes first");
                    break;

                case 3:
                    int index = text.indexOf(key);

                    if (index != -1) {
                        System.out.println("First occurrence: " + index);

                        System.out.print("Enter replacement word: ");
                        String replace = sc.nextLine();

                        text = text.replace(key, replace);
                        System.out.println("Updated text: " + text);
                    }
                    else {
                        System.out.println("Keyword not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter start position: ");
                    int start = sc.nextInt();

                    System.out.print("Enter end position: ");
                    int end = sc.nextInt();

                    if (start >= 0 && end <= text.length()
                            && start < end) {
                        System.out.println("Substring: "
                                + text.substring(start, end));
                    }
                    else {
                        System.out.println("Invalid positions");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
