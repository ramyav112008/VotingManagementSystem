import java.io.*;
import java.util.*;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

public class VotingManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static final String VOTER_FILE = "voters.txt";
    static final String CANDIDATE_FILE = "candidates.txt";
    static final String VOTE_FILE = "votes.txt";
    static final String LOG_FILE = "audit_logs.txt";

    static final String ADMIN_PASSWORD = "admin123";

    // Voter Class
    static class Voter {
        String id, name, username, password;
        boolean hasVoted;

        Voter(String id, String name, String username,
              String password, boolean hasVoted) {

            this.id = id;
            this.name = name;
            this.username = username;
            this.password = password;
            this.hasVoted = hasVoted;
        }
    }

    // Candidate Class
    static class Candidate {
        String id, name, party;

        Candidate(String id, String name, String party) {
            this.id = id;
            this.name = name;
            this.party = party;
        }
    }

    // Main Method
    public static void main(String[] args) {

        System.out.println("\n========================================");
        System.out.println("       VOTING MANAGEMENT SYSTEM");
        System.out.println("========================================");

        while (true) {

            System.out.println("\n--------------- MAIN MENU ---------------");
            System.out.println("1. Voter Registration");
            System.out.println("2. Voter Login");
            System.out.println("3. Candidate Management");
            System.out.println("4. View Candidates");
            System.out.println("5. Cast Vote");
            System.out.println("6. View Election Results");
            System.out.println("7. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    registerVoter();
                    break;

                case 2:
                    loginVoter();
                    break;

                case 3:
                    manageCandidates();
                    break;

                case 4:
                    displayCandidates();
                    break;

                case 5:
                    castVote();
                    break;

                case 6:
                    viewResults();
                    break;

                case 7:
                    System.out.println("\nThank you for using the system!");
                    System.out.println("Exiting application...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Enter 1-7.");
            }
        }
    }

    // Integer Input
    static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Text Input
    static String readText(String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine().trim();

            if (!input.isEmpty() && !input.contains("|")) {
                return input;
            }

            System.out.println("Invalid input. Try again.");
        }
    }

    // Password Hashing
    static String hashPassword(String password) {

        try {

            MessageDigest md =
                MessageDigest.getInstance("SHA-256");

            byte[] hash = md.digest(
                password.getBytes(StandardCharsets.UTF_8)
            );

            StringBuilder result = new StringBuilder();

            for (byte b : hash) {
                result.append(String.format("%02x", b & 0xff));
            }

            return result.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Read Voters
    static ArrayList<Voter> getVoters() {

        ArrayList<Voter> voters = new ArrayList<>();

        try (BufferedReader br =
                 new BufferedReader(new FileReader(VOTER_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 5) {

                    voters.add(new Voter(
                        data[0], data[1], data[2],
                        data[3], Boolean.parseBoolean(data[4])
                    ));
                }
            }

        } catch (IOException e) {
            // No voter file exists yet.
        }

        return voters;
    }

    // Save Voters
    static boolean saveVoters(ArrayList<Voter> voters) {

        try (PrintWriter pw =
                 new PrintWriter(new FileWriter(VOTER_FILE))) {

            for (Voter v : voters) {

                pw.println(
                    v.id + "|" + v.name + "|" +
                    v.username + "|" + v.password + "|" +
                    v.hasVoted
                );
            }

            return !pw.checkError();

        } catch (IOException e) {

            System.out.println("Error saving voter information.");
            return false;
        }
    }

    // Voter Registration
    static void registerVoter() {

        System.out.println("\n========== VOTER REGISTRATION ==========");

        String name = readText("Enter full name: ");
        String username = readText("Create username: ");
        String password = readText("Create password: ");

        ArrayList<Voter> voters = getVoters();

        for (Voter v : voters) {

            if (v.username.equalsIgnoreCase(username)) {

                System.out.println("Username already exists!");
                return;
            }
        }

        String id = "V" + (1001 + voters.size());

        Voter voter = new Voter(
            id,
            name,
            username,
            hashPassword(password),
            false
        );

        voters.add(voter);

        if (!saveVoters(voters)) {
            return;
        }

        System.out.println("\nRegistration Successful!");
        System.out.println("Your Voter ID: " + id);

        writeLog("New voter registered: " + username);
    }

    // Voter Authentication
    static Voter authenticate() {

        System.out.println("\n============== VOTER LOGIN ==============");

        String username = readText("Enter username: ");
        String password = readText("Enter password: ");

        String hashedPassword = hashPassword(password);

        ArrayList<Voter> voters = getVoters();

        for (Voter v : voters) {

            if (v.username.equals(username) &&
                v.password.equals(hashedPassword)) {

                System.out.println("\nLogin Successful!");
                return v;
            }
        }

        System.out.println("Invalid username or password.");

        writeLog("Failed login attempt: " + username);

        return null;
    }

    // Voter Login
    static void loginVoter() {

        Voter voter = authenticate();

        if (voter != null) {

            System.out.println("\nWelcome, " + voter.name);
            System.out.println("Voter ID: " + voter.id);

            System.out.println(
                "Voting Status: " +
                (voter.hasVoted ? "Already Voted" : "Not Yet Voted")
            );
        }
    }

    // Read Candidates
    static ArrayList<Candidate> getCandidates() {

        ArrayList<Candidate> candidates = new ArrayList<>();

        try (BufferedReader br =
                 new BufferedReader(new FileReader(CANDIDATE_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 3) {

                    candidates.add(new Candidate(
                        data[0], data[1], data[2]
                    ));
                }
            }

        } catch (IOException e) {
            // No candidate file exists yet.
        }

        return candidates;
    }

    // Candidate Management
    static void manageCandidates() {

        System.out.println("\n========== ADMIN LOGIN ==========");

        String password = readText("Enter admin password: ");

        if (!password.equals(ADMIN_PASSWORD)) {

            System.out.println("Access Denied!");
            return;
        }

        System.out.println("\nAdmin Login Successful!");

        String name = readText("Enter candidate name: ");
        String party = readText("Enter party name: ");

        ArrayList<Candidate> candidates = getCandidates();

        String id = "C" + (1001 + candidates.size());

        Candidate candidate =
            new Candidate(id, name, party);

        candidates.add(candidate);

        try (PrintWriter pw =
                 new PrintWriter(new FileWriter(CANDIDATE_FILE))) {

            for (Candidate c : candidates) {

                pw.println(
                    c.id + "|" + c.name + "|" + c.party
                );
            }

            if (pw.checkError()) {
                System.out.println("Error saving candidates.");
                return;
            }

            System.out.println("\nCandidate Added Successfully!");
            System.out.println("Candidate ID: " + id);

            writeLog("Candidate added: " + name);

        } catch (IOException e) {

            System.out.println("Error saving candidate information.");
        }
    }

    // Display Candidates
    static void displayCandidates() {

        System.out.println("\n========== CANDIDATE LIST ==========");

        ArrayList<Candidate> candidates = getCandidates();

        if (candidates.isEmpty()) {

            System.out.println("No candidates available.");
            return;
        }

        System.out.printf("%-15s %-25s %-20s%n",
            "Candidate ID", "Name", "Party");

        System.out.println("--------------------------------------------------");

        for (Candidate c : candidates) {

            System.out.printf("%-15s %-25s %-20s%n",
                c.id, c.name, c.party);
        }
    }

    // Cast Vote
    static void castVote() {

        Voter voter = authenticate();

        if (voter == null) {
            return;
        }

        ArrayList<Voter> voters = getVoters();

        for (Voter v : voters) {

            if (v.username.equals(voter.username) && v.hasVoted) {

                System.out.println("You have already voted!");
                return;
            }
        }

        ArrayList<Candidate> candidates = getCandidates();

        if (candidates.isEmpty()) {

            System.out.println("No candidates available.");
            return;
        }

        System.out.println("\n========== CAST YOUR VOTE ==========");

        for (Candidate c : candidates) {

            System.out.println(
                c.id + " - " + c.name + " (" + c.party + ")"
            );
        }

        String candidateId =
            readText("\nEnter candidate ID: ");

        Candidate selected = null;

        for (Candidate c : candidates) {

            if (c.id.equalsIgnoreCase(candidateId)) {

                selected = c;
                break;
            }
        }

        if (selected == null) {

            System.out.println("Invalid candidate ID!");
            return;
        }

        // Record candidate choice separately.
        try (PrintWriter pw =
                 new PrintWriter(new FileWriter(VOTE_FILE, true))) {

            pw.println(selected.id);

            if (pw.checkError()) {
                System.out.println("Unable to record vote.");
                return;
            }

        } catch (IOException e) {

            System.out.println("Error recording vote.");
            return;
        }

        // Update voter status.
        for (Voter v : voters) {

            if (v.username.equals(voter.username)) {

                v.hasVoted = true;
                break;
            }
        }

        if (!saveVoters(voters)) {

            System.out.println(
                "Warning: voter status could not be saved. " +
                "This demonstration system should not be used for real elections."
            );
            return;
        }

        System.out.println("\nYour vote has been recorded!");
        System.out.println("Thank you for participating.");

        writeLog("Vote recorded for voter: " + voter.username);
    }

    // View Election Results
    static void viewResults() {

        System.out.println("\n========== ELECTION RESULTS ==========");

        ArrayList<Candidate> candidates = getCandidates();

        if (candidates.isEmpty()) {

            System.out.println("No candidates available.");
            return;
        }

        HashMap<String, Integer> results = new HashMap<>();

        for (Candidate c : candidates) {

            results.put(c.id, 0);
        }

        try (BufferedReader br =
                 new BufferedReader(new FileReader(VOTE_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                String id = line.trim();

                if (results.containsKey(id)) {

                    results.put(id, results.get(id) + 1);
                }
            }

        } catch (IOException e) {
            System.out.println("No votes recorded yet.");
        }

        int totalVotes = 0;

        for (Candidate c : candidates) {

            int count = results.get(c.id);

            totalVotes += count;

            System.out.println("\nCandidate: " + c.name);
            System.out.println("Party: " + c.party);
            System.out.println("Votes Received: " + count);
        }

        System.out.println("\n--------------------------------");
        System.out.println("Total Votes: " + totalVotes);
        System.out.println("--------------------------------");

        writeLog("Election results viewed.");
    }

    // Audit Logs
    static void writeLog(String activity) {

        try (PrintWriter pw =
                 new PrintWriter(new FileWriter(LOG_FILE, true))) {

            pw.println(new Date() + " - " + activity);

        } catch (IOException e) {

            System.out.println("Unable to write audit log.");
        }
    }
}