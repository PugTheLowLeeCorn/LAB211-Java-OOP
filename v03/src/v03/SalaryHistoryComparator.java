package v03;

import java.util.Comparator;

/**
 * Compares salary history records by worker code.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class SalaryHistoryComparator implements Comparator<SalaryHistory> {

    /**
     * Compares two salary history records by worker code.
     *
     * @param history1 first salary history
     * @param history2 second salary history
     * @return comparison result
     */
    @Override
    public int compare(SalaryHistory history1, SalaryHistory history2) {
        return history1.getCode().compareToIgnoreCase(history2.getCode());
    }
}