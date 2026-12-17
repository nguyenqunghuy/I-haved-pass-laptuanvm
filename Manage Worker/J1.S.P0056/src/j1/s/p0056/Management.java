package j1.s.p0056;

import java.util.ArrayList;
import java.util.List;

public class Management {

    private final List<Worker> workers = new ArrayList<>();
    private final List<SalaryHistory> salaryHistories = new ArrayList<>();

    public boolean addWorker(Worker worker) throws Exception {
        return false;
    }

    public boolean changeSalary(SalaryStatus status, String code, double amount) {
        return false;
    }

    public List<SalaryHistory> getInfomationSalary() {
        return null;
    }

    public boolean checkCodeExist(String code) {
        return false;
    }
}
