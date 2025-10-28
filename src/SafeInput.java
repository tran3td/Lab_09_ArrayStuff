import java.util.Scanner;

public class SafeInput {
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal;
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                if (retVal >= low && retVal <= high) {
                    pipe.nextLine(); // clear EOL
                    return retVal;
                } else {
                    System.out.println("Input out of range. Try again.");
                }
            } else {
                System.out.println("Invalid integer. Try again.");
                pipe.nextLine(); // clear bad input
            }
        }
    }
}