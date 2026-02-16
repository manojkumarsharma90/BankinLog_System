package projectbanking;

import java.util.HashMap;
import java.util.*;

interface SuspiciousDetector {
    List<LogEntry> detect(List<LogEntry> allLogs,
                          HashMap<String, List<LogEntry>> accountLogs);
}




class BasicSuspiciousDetector implements SuspiciousDetector {

    @Override
    public List<LogEntry> detect(List<LogEntry> allLogs,
                                 HashMap<String, List<LogEntry>> accountLogs) {

        List<LogEntry> suspicious = new ArrayList<>();

        for (LogEntry log : allLogs) {

            // Rule 1: Withdrawal > 50000
            if (log.getActionType() == ActionType.WITHDRAW &&
                    log.getAmount() > 50000) {
                suspicious.add(log);
            }

            // Rule 2: More than 3 FAILED_LOGIN in last 5 logs
            List<LogEntry> accountLogList =
                    accountLogs.get(log.getAccountNumber());

            if (accountLogList != null && accountLogList.size() >= 5) {

                int size = accountLogList.size();
                int failedCount = 0;

                for (int i = size - 5; i < size; i++) {
                    LogEntry l = accountLogList.get(i);
                    if (l.getActionType() == ActionType.FAILED_LOGIN) {
                        failedCount++;
                    }
                }

                if (failedCount > 3) {
                    suspicious.add(log);
                }
            }
        }

        return suspicious;
    }
}
