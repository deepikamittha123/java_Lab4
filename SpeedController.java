import java.util.Scanner;

class SpeedController {

    // Method to check speed
    public void checkSpeed(int speed) {
        if (speed > 100) {
            // Throwing an exception if speed exceeds limit
            throw new ArithmeticException("Speed limit exceeded!");
        } else {
            System.out.println("Speed is normal.");
        }
    }

    public static void main(String[] args) {
        SpeedController sc = new SpeedController();

        try {
            // First call with safe speed
            sc.checkSpeed(80);

            // Second call with unsafe speed
            sc.checkSpeed(120);

        } catch (ArithmeticException e) {
            // Catching exception and printing message
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}
