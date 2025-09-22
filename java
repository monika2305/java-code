import java.util.Scanner;

// Base class Person
class Person {
    String name;

    // Method to take name input
    void inputName() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = sc.nextLine();
    }

    // Method to display name
    void displayName() {
        System.out.println("Name: " + name);
    }
}

// Derived class Citizen inheriting from Person
class Citizen extends Person {
    int age;

    // Method to take age input
    void inputAge() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        age = sc.nextInt();
    }

    // Method to display age
    void displayAge() {
        System.out.println("Age: " + age);
    }
}

// Main class to run the program
public class MainPerson {
    public static void main(String[] args) {
        Citizen citizen = new Citizen();
        citizen.inputName();      // Prompt and read name
        citizen.displayName();    // Display name
        citizen.inputAge();       // Prompt and read age
        citizen.displayAge();     // Display age
    }
}











