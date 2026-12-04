import java.util.Scanner;

public class Main {
    private static final String AUTHORITY_PIN = "1234";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Election election = new Election();
        VotingManager votingManager = new VotingManager(election);
        ResultAnalyzer resultAnalyzer = new ResultAnalyzer(election);

        System.out.println("==================================================");
        System.out.println("   UNIVERSITY ELECTION & VOTING INTEGRITY SYSTEM  ");
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n--- Select Your Role ---");
            System.out.println("1. Voter");
            System.out.println("2. Election Authority (Conductor)");
            System.out.println("3. Exit Simulator");
            System.out.print("Enter your choice (1-3): ");

            String roleChoice = scanner.nextLine().trim();

            switch (roleChoice) {
                case "1":
                    handleVoterMenu(scanner, votingManager);
                    break;
                case "2":
                    System.out.print("Enter Authority PIN: ");
                    String enteredPin = scanner.nextLine().trim();
                    if (AUTHORITY_PIN.equals(enteredPin)) {
                        handleAuthorityMenu(scanner, election, votingManager, resultAnalyzer);
                    } else {
                        System.out.println("Access Denied: Incorrect Authority PIN.");
                    }
                    break;
                case "3":
                    System.out.println("Exiting University Voting Simulator. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private static void handleVoterMenu(Scanner scanner, VotingManager votingManager) {
        while (true) {
            System.out.println("\n--- Voter Booth Menu ---");
            System.out.println("1. View Candidates");
            System.out.println("2. Cast a Vote");
            System.out.println("3. Back to Role Selection");
            System.out.print("Enter your choice (1-3): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    votingManager.displayCandidates();
                    break;
                case "2":
                    votingManager.castVote(scanner);
                    break;
                case "3":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 3.");
            }
        }
    }

    private static void handleAuthorityMenu(
            Scanner scanner,
            Election election,
            VotingManager votingManager,
            ResultAnalyzer resultAnalyzer) {
        while (true) {
            System.out.println("\n--- Election Authority Menu ---");
            System.out.println("1. View Candidates");
            System.out.println("2. View Live Report & Turnout");
            System.out.println("3. View Duplicate Vote Attempts");
            System.out.println("4. Close Election & Finalize Results");
            System.out.println("5. Back to Role Selection");
            System.out.print("Enter your choice (1-5): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    votingManager.displayCandidates();
                    break;
                case "2":
                    resultAnalyzer.displayResultsReport();
                    break;
                case "3":
                    votingManager.displayDuplicateAttempts();
                    break;
                case "4":
                    election.closeElection();
                    System.out.println("\n[NOTICE] Election has been officially CLOSED.");
                    resultAnalyzer.displayResultsReport();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }
}