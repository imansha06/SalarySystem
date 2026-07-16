import java.util.*;

public class SalarySystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--------------------------------------------------------------");
            System.out.println("|                  SALARY INFORMATION SYSTEM                 |");
            System.out.println("--------------------------------------------------------------\n");
            System.out.println("    [1] Calculate Income Tax");
            System.out.println("    [2] Calculate Annual Bonus");
            System.out.println("    [3] Calculate Loan amount");
            System.out.println("    [4] Exit\n");
            
            System.out.print("Enter an option to continue > ");
            
            
            if (input.hasNextInt()) {
                int option = input.nextInt();
                input.nextLine(); 

                switch (option) {
                    case 1:
                        calculateTax(input);
                        break;
                    case 2:
                        calculateBonus(input);
                        break;
                    case 3:
                        calculateLoan(input);
                        break;
                    case 4:
                        System.out.println("Exiting System... Goodbye!");
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid option! Please choose 1, 2, 3, or 4.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine(); 
            }
        }
        input.close();
    }

    
    public static void calculateTax(Scanner input) {
        System.out.println("\n---------- Calculate Income Tax ----------");
        System.out.print("Input Employee name   - ");
        String name = input.nextLine();
        System.out.print("Input Employee salary - ");
        double salary = input.nextDouble();

        double tax = 0;
        double taxableIncome = salary - 100000;

        if (taxableIncome > 0) {
            
            double slab = 41666.6666667; 
            double[] rates = {0.06, 0.12, 0.18, 0.24, 0.30};

            for (double rate : rates) {
                if (taxableIncome > slab) {
                    tax += slab * rate;
                    taxableIncome -= slab;
                } else {
                    tax += taxableIncome * rate;
                    taxableIncome = 0;
                    break;
                }
            }
            
            if (taxableIncome > 0) {
                tax += taxableIncome * 0.36;
            }
        }
        System.out.println("You have to pay Income Tax per month: " + (int)tax);
    }

    
    public static void calculateBonus(Scanner input) {
        System.out.println("\n---------- Calculate Annual Bonus ----------");
        System.out.print("Input Employee name   - ");
        String name = input.nextLine();
        System.out.print("Input Employee salary - ");
        double salary = input.nextDouble();

        double bonus;
        if (salary < 100000) {
            bonus = 5000;
        } else if (salary < 200000) {
            bonus = salary * 0.10;
        } else if (salary < 300000) {
            bonus = salary * 0.15;
        } else if (salary < 400000) {
            bonus = salary * 0.20;
        } else {
            bonus = salary * 0.35;
        }

        System.out.println("Annual bonus - " + bonus);
    }

    
    public static void calculateLoan(Scanner input) {
        System.out.println("\n---------- Calculate Loan Amount ----------");
        System.out.print("Input Employee name   - ");
        String name = input.nextLine();
        System.out.print("Input Employee salary - ");
        double salary = input.nextDouble();

        if (salary <= 50000) {
            System.out.println("You can not get a loan because your salary less than Rs.50 000...");
            return;
        }

        System.out.print("Enter number of years : ");
        int years = input.nextInt();
        
        if (years > 5) {
            System.out.println("Maximum loan period is 5 years.");
            return;
        }

        double r = 0.15; 
        int n = years * 12; 
        double monthlyInstallment = salary * 0.60;

        
        double loanAmount = monthlyInstallment * (1 - Math.pow(1 + (r/12), -n)) / (r/12);
        
        
        long finalLoan = Math.round(loanAmount / 1000.0) * 1000;
        System.out.println("You can get Loan Amount : " + finalLoan);
    }
}

