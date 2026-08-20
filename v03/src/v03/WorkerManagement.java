package v03;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * Manages workers and salary adjustment history.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 13/08/2026
 */
public class WorkerManagement {

    private final List<Worker> workers;
    private final List<SalaryHistory> salaryHistories;
    private final Validation validation;

    /**
     * Creates worker lists and validation object.
     */
    public WorkerManagement() {
        workers = new ArrayList<>();
        salaryHistories = new ArrayList<>();
        validation = new Validation();
    }

    /**
     * Runs the worker management menu.
     */
    public void run() {
        int choice;

        do {
            System.out.println("======== Worker Management ========");
            System.out.println("1. Add Worker");
            System.out.println("2. Up salary");
            System.out.println("3. Down salary");
            System.out.println("4. Display Information salary");
            System.out.println("5. Exit");

            choice = validation.inputInRange("Please choose: ", 1, 5);

            switch (choice) {
                case 1:
                    inputWorker();
                    break;

                case 2:
                    inputSalaryChange(SalaryStatus.UP);
                    break;

                case 3:
                    inputSalaryChange(SalaryStatus.DOWN);
                    break;

                case 4:
                    displaySalaryHistory();
                    break;

                case 5:
                    System.out.println("Exit program.");
                    break;
            }
        } while (choice != 5);
    }

    /**
     * Inputs worker information and adds a worker.
     */
    private void inputWorker() {
        System.out.println("--------- Add Worker ----------");

        String code;

        // Repeat until worker code is not duplicated
        do {
            code = validation.inputString("Enter Code: ");

            if (findWorker(code) != null) {
                System.out.println("Worker code already exists.");
            }
        } while (findWorker(code) != null);

        String name = validation.inputString("Enter Name: ");
        int age = validation.inputInRange("Enter Age: ", 18, 50);
        double salary = validation.inputPositiveDouble("Enter Salary: ");
        String workLocation = validation.inputString("Enter work location: ");

        Worker worker = new Worker(code, name, age, salary, workLocation);

        try {
            if (addWorker(worker)) {
                System.out.println("Add worker successful.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Inputs information to change worker salary.
     *
     * @param status salary adjustment status
     */
    private void inputSalaryChange(SalaryStatus status) {
        System.out.println("------- Up/Down Salary --------");

        String code;

        // Repeat until worker code exists
        do {
            code = validation.inputString("Enter Code: ");

            if (findWorker(code) == null) {
                System.out.println("Worker code does not exist.");
            }
        } while (findWorker(code) == null);

        double amount = validation.inputPositiveDouble("Enter Salary: ");

        if (changeSalary(status, code, amount)) {
            System.out.println("Change salary successful.");
        }
    }

    /**
     * Adds a worker to the worker list.
     *
     * @param worker worker information
     * @return true if worker is added
     * @throws Exception when worker data is invalid or code is duplicated
     */
    public boolean addWorker(Worker worker) throws Exception {
        if (worker == null) {
            throw new Exception("Worker data does not exist.");
        }

        if (worker.getCode() == null || worker.getCode().trim().isEmpty()) {
            throw new Exception("Worker code cannot be empty.");
        }

        if (findWorker(worker.getCode()) != null) {
            throw new Exception("Worker code already exists.");
        }

        workers.add(worker);
        return true;
    }

    /**
     * Changes worker salary and saves salary history.
     *
     * @param status salary adjustment status
     * @param code worker code
     * @param amount adjustment amount
     * @return true if salary is changed
     */
    public boolean changeSalary(SalaryStatus status, String code, double amount) {
        Worker worker = findWorker(code);

        if (worker == null || status == null || amount <= 0) {
            return false;
        }

        // Increase or decrease worker salary
        if (status == SalaryStatus.UP) {
            worker.setSalary(worker.getSalary() + amount);
        } else {
            worker.setSalary(worker.getSalary() - amount);
        }

        // Save salary adjustment history
        SalaryHistory history = new SalaryHistory(
                worker.getCode(),
                worker.getName(),
                worker.getAge(),
                worker.getSalary(),
                status,
                getCurrentDate());

        salaryHistories.add(history);
        return true;
    }

    /**
     * Gets salary history sorted by worker code.
     *
     * @return sorted salary history list
     */
    public List<SalaryHistory> getInfomationSalary() {
        List<SalaryHistory> result = new ArrayList<>(salaryHistories);

        Collections.sort(result, new SalaryHistoryComparator());

        return result;
    }

    /**
     * Finds a worker by worker code.
     *
     * @param code worker code
     * @return worker if found, otherwise null
     */
    private Worker findWorker(String code) {
        for (Worker worker : workers) {
            if (worker.getCode().equalsIgnoreCase(code)) {
                return worker;
            }
        }

        return null;
    }

    /**
     * Gets the current date.
     *
     * @return current date in dd/MM/yyyy format
     */
    private String getCurrentDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        return dateFormat.format(new Date());
    }

    /**
     * Displays all salary adjustment history.
     */
    private void displaySalaryHistory() {
        System.out.println(
                "---------------- Display Information Salary ----------------");

        System.out.printf(
                "%-10s %-20s %-5s %-12s %-10s %-12s%n",
                "Code", "Name", "Age", "Salary", "Status", "Date");

        for (SalaryHistory history : getInfomationSalary()) {
            System.out.printf(
                    "%-10s %-20s %-5d %-12.2f %-10s %-12s%n",
                    history.getCode(),
                    history.getName(),
                    history.getAge(),
                    history.getSalary(),
                    history.getStatus(),
                    history.getDate());
        }
    }
}
