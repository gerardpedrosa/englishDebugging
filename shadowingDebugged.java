public class shadowingDebugged {
    static int value = 10;  // Global value before the loop

    public static void main(String[] args) {

        System.out.println("Before loop (global value): " + value);
        // Diff Debugging: compare value before entering the block

        for (int i = 0; i < 3; i++) {

            // ERROR: this local variable hides the global one
            int value = 0;  // Shadowing

            value++;  // Only increases the local variable, not the global one
            System.out.println("Inside loop (local value): " + value);
            // Diff Debugging: result is always 1 → shows something is wrong
        }

        System.out.println("After loop (global value): " + value);
        // Diff Debugging: global value is still 10 → the loop never changed it
    }
}
