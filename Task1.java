import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Initialize result list to avoid NullPointerException while adding accounts.
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Return empty list when input list is null instead of failing in production.
        if (accounts == null) {
            return result;
        }

        // FIX: Create current date once, instead of creating a new Date object inside every loop iteration.
        Date today = new Date();

        for (LoanAccount account : accounts) {
            // FIX: Skip null account and null dueDate because dueDate may be null for restructured accounts.
            if (account != null
                    && account.getDueDate() != null
                    && account.getDueDate().before(today)
                    && account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }

        return result;
    }
}