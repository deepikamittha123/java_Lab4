// Custom Exception Class
class MinorAgeException extends Exception {
    public MinorAgeException(String message) {
        super(message);
    }
}

// VotingMachine Class
class VotingMachine {
    public void castVote(int age) throws MinorAgeException {
        if (age < 18) {
            throw new MinorAgeException("Voter is not eligible to vote.");
        } else {
            System.out.println("Vote cast successfully.");
        }
    }
}

// Main Class
public class CustomExcep{
    public static void main(String[] args) {
        VotingMachine vm = new VotingMachine();

        try {
            vm.castVote(20); // Example: age less than 18
        } catch (MinorAgeException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }
}
