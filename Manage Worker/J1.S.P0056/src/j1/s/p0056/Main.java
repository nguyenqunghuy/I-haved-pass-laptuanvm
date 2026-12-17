package j1.s.p0056;

public class Main {

    public static void main(String[] args) {
        Management management = new Management();
        // loop until user chooses option 5 to exit
        while (true) {
            //1. Display menu
            Display.displayMenu();
            //2. Input user choice
            int choice = InputData.inputInteger("Enter your choice: ", 1, 5);
            //3. Perform function based on selected option
            switch (choice) {
                //Option 1: Add worker
                case 1: {
                    //1.1 Display title of add worker
                    Display.displayTitle("--------- Add Worker ----------");
                    //1.2 Input worker information with code not duplicated
                    Worker worker = InputData.inputWorker(management);
                    //1.3 Add worker to DB
                    management.addWorker(worker);
                    break;
                }
                //Option 2: Increase salary
                case 2: {
                    //2.1 Display title of up salary
                    Display.displayTitle("------- Up/Down Salary --------");
                    //2.2 Input code existed in DB
                    String code = InputData.inputExistedCode(management);
                    //2.3 Input amount of money to raise
                    double amount = InputData.inputPositiveDouble("Enter Salary: ");
                    //2.4 Increase salary and save salary history
                    management.changeSalary(SalaryStatus.UP, code, amount);
                    break;
                }
                //Option 3: Decrease salary
                case 3: {
                    //3.1 Display title of down salary
                    Display.displayTitle("------- Up/Down Salary --------");
                    //3.2 Input code existed in DB
                    String code = InputData.inputExistedCode(management);
                    //3.3 Input amount of money to cut
                    double amount = InputData.inputPositiveDouble("Enter Salary: ");
                    //3.4 Decrease salary and save salary history
                    management.changeSalary(SalaryStatus.DOWN, code, amount);
                    break;
                }
                //Option 4: Display information salary
                case 4: {
                    //4.1 Display title of information salary
                    Display.displayTitle("--------------------Display Information Salary-----------------------");
                    //4.2 Display list of adjusted salary workers sorted by code
                    Display.displaySalaryHistory(management.getInfomationSalary());
                    break;
                }
                //Option 5: Exit program
                case 5:
                    return;
            }
        }
    }
}
