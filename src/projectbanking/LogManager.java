package projectbanking;

import java.util.*;

class LogManager {

    private List<LogEntry> allLogs = new ArrayList<>();
    private HashMap<String, List<LogEntry>> accountLogs = new HashMap<>();
    private HashMap<ActionType, List<LogEntry>> actionLogs = new HashMap<>();
    private Deque<LogEntry> recentLogs = new ArrayDeque<>();

    private SuspiciousDetector detector;

    public LogManager(SuspiciousDetector detector) {
        this.detector = detector;
    }

    // Feature 1: Add Log
    public void addLog(LogEntry log) {

        allLogs.add(log);

        accountLogs
                .computeIfAbsent(log.getAccountNumber(),
                        k -> new ArrayList<>())
                .add(log);

        actionLogs
                .computeIfAbsent(log.getActionType(),
                        k -> new ArrayList<>())
                .add(log);

        recentLogs.addLast(log);
    }

    // Feature 2: Get logs by account
    public List<LogEntry> getLogsByAccount(String account) {
        return accountLogs.getOrDefault(account,
                new ArrayList<>());
    }

    // Feature 3: Recent N Logs
    public List<LogEntry> getRecentLogs(int n) {

        List<LogEntry> result = new ArrayList<>();
        Iterator<LogEntry> iterator =
                recentLogs.descendingIterator();

        while (iterator.hasNext() && n-- > 0) {
            result.add(iterator.next());
        }

        return result;
    }

    // Feature 4: Suspicious detection
    public List<LogEntry> detectSuspicious() {
        return detector.detect(allLogs, accountLogs);
    }

    // Feature 5: Search by Action Type
    public List<LogEntry> searchByAction(ActionType type) {
        return actionLogs.getOrDefault(type,
                new ArrayList<>());
    }
}
