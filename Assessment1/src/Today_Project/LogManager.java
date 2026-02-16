package Today_Project;

import java.util.*;

public class LogManager implements SuspiciousDetector {

    private List<LogEntry> allLogs = new ArrayList<>();

    private Map<String, List<LogEntry>> accountMap = new HashMap<>();

    private Map<ActionType, List<LogEntry>> actionMap = new HashMap<>();

    private Deque<LogEntry> recentLogs = new ArrayDeque<>();

    public void addLog(LogEntry log) {
        allLogs.add(log);

        accountMap.putIfAbsent(log.getAccountNumber(), new ArrayList<>());
        accountMap.get(log.getAccountNumber()).add(log);

        actionMap.putIfAbsent(log.getActionType(), new ArrayList<>());
        actionMap.get(log.getActionType()).add(log);

        recentLogs.addFirst(log);
    }

    public List<LogEntry> getLogsByAccount(String acc) {
        return accountMap.getOrDefault(acc, new ArrayList<>());
    }

    public List<LogEntry> getLogsByAction(ActionType type) {
        return actionMap.getOrDefault(type, new ArrayList<>());
    }

    public List<LogEntry> getRecentLogs(int n) {
        List<LogEntry> result = new ArrayList<>();
        int count = 0;

        for (LogEntry log : recentLogs) {
            if (count == n) break;
            result.add(log);
            count++;
        }
        return result;
    }

    @Override
    public List<LogEntry> detectSuspicious() {
        List<LogEntry> suspicious = new ArrayList<>();

        for (String acc : accountMap.keySet()) {
            List<LogEntry> logs = accountMap.get(acc);

            int failedCount = 0;
            int size = logs.size();

            for (int i = Math.max(0, size - 5); i < size; i++) {
                LogEntry log = logs.get(i);

                if (log.getActionType() == ActionType.FAILED_LOGIN)
                    failedCount++;

                if (log.getActionType() == ActionType.WITHDRAW && log.getAmount() > 50000)
                    suspicious.add(log);
            }

            if (failedCount > 3) {
                for (int i = Math.max(0, size - 5); i < size; i++) {
                    suspicious.add(logs.get(i));
                }
            }
        }
        return suspicious;
    }
}
