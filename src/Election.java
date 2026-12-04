import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Election {
    private Map<String, Candidate> candidates;
    private Map<String, Voter> voters;
    private List<String> duplicateAttempts;
    private boolean isElectionClosed;

    public Election() {
        candidates = new LinkedHashMap<>();
        voters = new HashMap<>();
        duplicateAttempts = new ArrayList<>();
        isElectionClosed = false;
        initializeData();
    }

    private void initializeData() {
        candidates.put("C1", new Candidate("C1", "Aarav"));
        candidates.put("C2", new Candidate("C2", "Meera"));
        candidates.put("C3", new Candidate("C3", "Keerthi"));

        for (int i = 1; i <= 100; i++) {
            String id = String.valueOf(i);
            voters.put(id, new Voter(id, "Voter_" + i));
        }
    }

    public Map<String, Candidate> getCandidates() {
        return candidates;
    }

    public Map<String, Voter> getVoters() {
        return voters;
    }

    public List<String> getDuplicateAttempts() {
        return duplicateAttempts;
    }

    public void logDuplicateAttempt(String voterId) {
        duplicateAttempts.add("Voter ID: " + voterId + " (Attempt #" + (duplicateAttempts.size() + 1) + ")");
    }

    public boolean isElectionClosed() {
        return isElectionClosed;
    }

    public void closeElection() {
        this.isElectionClosed = true;
    }
}