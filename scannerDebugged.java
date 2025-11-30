import java.util.Scanner;

public class scannerDebugged {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine(); // Clear leftover newline
        System.out.print("Enter name: ");
        String name = sc.nextLine(); // Now reads correctly
        System.out.println("Name: " + name);
    }
}

