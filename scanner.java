import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt(); // Leaves a newline
        System.out.print("Enter name: ");
        String name = sc.nextLine(); // Reads leftover newline
        System.out.println("Name: " + name); // Prints empty
    }
}
