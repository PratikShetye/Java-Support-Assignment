package com.tyss;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

	public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Initialize result list
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Handle null accounts list
        if (accounts == null) {
            return result;
        }

        for (LoanAccount account : accounts) {

            // FIX: dueDate can be null
            if (account.getDueDate() != null
                    && account.getDueDate().before(new Date())) {

                // Only add accounts having positive balance
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }

}
