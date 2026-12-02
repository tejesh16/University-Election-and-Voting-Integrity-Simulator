import java.util.Scanner;

public class Main {
    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Election election = new Election();
        VotingManager votingManager = new VotingManager(election);
        ResultAnalyzer resultAnalyzer = new ResultAnalyzer(election);

        while (true) {
            System.out.println("\n=== UNIVERSITY ELECTION SYSTEM ===");
            System.out.println("1. Voter Menu");
            System.out.println("2. Voting Authority Menu");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");

            switch (scanner.nextLine().trim()) {
                case "1":
                    voterMenu(scanner, election, votingManager, resultAnalyzer);
                    break;
                case "2":
                    System.out.print("Enter authority password: ");
                    if (scanner.nextLine().equals(ADMIN_PASSWORD)) {
                        authorityMenu(scanner, election, votingManager, resultAnalyzer);
                    } else {
                        System.out.println("Wrong password. Access denied.");
                    }
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void voterMenu(Scanner scanner, Election election,
                                  VotingManager votingManager, ResultAnalyzer resultAnalyzer) {
        while (true) {
            System.out.println("\n--- Voter Menu ---");
            System.out.println("1. View Candidates");
            System.out.println("2. Cast a Vote");
            System.out.println("3. View Final Result");
            System.out.println("4. Back");
            System.out.print("Enter your choice (1-4): ");

            switch (scanner.nextLine().trim()) {
                case "1":
                    votingManager.displayCandidates();
                    break;
                case "2":
                    votingManager.castVote(scanner);
                    break;
                case "3":
                    if (election.isElectionClosed()) {
                        resultAnalyzer.displayResultsReport();
                    } else {
                        System.out.println("Result will be available after the election closes.");
                    }
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void authorityMenu(Scanner scanner, Election election,
                                      VotingManager votingManager, ResultAnalyzer resultAnalyzer) {
        while (true) {
            System.out.println("\n--- Voting Authority Menu ---");
            System.out.println("1. View Candidates");
            System.out.println("2. View Live Report & Turnout");
            System.out.println("3. Close Election & Finalize Results");
            System.out.println("4. Back");
            System.out.print("Enter your choice (1-4): ");

            switch (scanner.nextLine().trim()) {
                case "1":
                    votingManager.displayCandidates();
                    break;
                case "2":
                    resultAnalyzer.displayResultsReport();
                    break;
                case "3":
                    if (election.isElectionClosed()) {
                        System.out.println("Election is already closed.");
                    } else {
                        election.closeElection();
                        System.out.println("Election has been CLOSED.");
                        resultAnalyzer.displayResultsReport();
                    }
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}