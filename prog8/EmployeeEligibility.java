/* Question 8
Consider an Employee Recruitment System that prints the candidate name based on age criteria. The name and age of the candidate are taken as input. Create two user-defined exceptions named “TooOlder” and “TooYounger”.
Write a separate method to validate age eligibility, and make this method declare that it may throw these exceptions using the throws keyword.
• If age > 45, the method should throw “TooOlder”
• If age < 18, the method should throw “TooYounger”
• Otherwise, print “Eligible” and display the candidate name
The main() method must call this validation method inside a try-catch block and handle both exceptions properly.
*/


import java.util.Scanner;

class TooOlder extends Exception {
    TooOlder(String msg) {
        super(msg);
    }
}

class TooYounger extends Exception {
    TooYounger(String msg) {
        super(msg);
    }
}

public class EmployeeEligibility {

    static void checkAge(String name, int age)
            throws TooOlder, TooYounger {

        if (age > 45) {
            throw new TooOlder("Candidate is too old");
        }
        else if (age < 18) {
            throw new TooYounger("Candidate is too young");
        }
        else {
            System.out.println("Eligible");
            System.out.println("Candidate Name: " + name);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter candidate name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        try {
            checkAge(name, age);
        }
        catch (TooOlder e) {
            System.out.println(e.getMessage());
        }
        catch (TooYounger e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
