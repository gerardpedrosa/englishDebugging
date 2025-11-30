public class shadowing {
    static int value = 10;
    
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            int value = 0;  // Shadowing
            value++;
            System.out.println("Value: " + value);
        }
        System.out.println("Final: " + value);
    }
}
