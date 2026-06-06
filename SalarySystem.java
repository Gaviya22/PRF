import java.util.*;
class SalarySystem{
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        
		System.out.println("-------------------------------------------");
        System.out.println("|        SALARY INFORMATION SYSTEM        |");
        System.out.println("-------------------------------------------");
        System.out.println("1. Calculate Income Tax");
        System.out.println("2. Calculate Annual Bonus");
        System.out.println("3. Calculate Loan Amount");
        System.out.print("Enter option: ");
        int option = input.nextInt();

        if(option == 1){
            System.out.print("Enter employee name: ");
            String name = input.next();
            System.out.print("Enter monthly salary: ");
            double salary = input.nextDouble();

            double tax = 0;

            if(salary > 100000){
                double remaining = salary - 100000;

                if(remaining > 41667){
                    tax += 41667 * 0.06;
                    remaining -= 41667;
                }else{
                    tax += remaining * 0.06;
                    remaining = 0;
                }

                if(remaining > 0){
                    if(remaining > 41667){
                        tax += 41667 * 0.12;
                        remaining -= 41667;
                    }else{
                        tax += remaining * 0.12;
                        remaining = 0;
                    }
                }

                if(remaining > 0){
                    if(remaining > 41667){
                        tax += 41667 * 0.18;
                        remaining -= 41667;
                    }else{
                        tax += remaining * 0.18;
                        remaining = 0;
                    }
                }

                if(remaining > 0){
                    if(remaining > 41667){
                        tax += 41667 * 0.24;
                        remaining -= 41667;
                    }else{
                        tax += remaining * 0.24;
                        remaining = 0;
                    }
                }

                if(remaining > 0){
                    if(remaining > 41667){
                        tax += 41667 * 0.30;
                        remaining -= 41667;
                    }else{
                        tax += remaining * 0.30;
                        remaining = 0;
                    }
                }

                if(remaining > 0){
                    tax += remaining * 0.36;
                }
            }

            System.out.println("Monthly Income Tax: Rs. " + tax);

        }else if(option == 2){
            System.out.print("Enter employee name: ");
            String name = input.next();
            System.out.print("Enter monthly salary: ");
            double salary = input.nextDouble();

            double bonus = 0;

            if(salary < 100000){
                bonus = 5000;
            }else if(salary < 200000){
                bonus = salary * 0.10;
            }else if(salary < 300000){
                bonus = salary * 0.15;
            }else if(salary < 400000){
                bonus = salary * 0.20;
            }else{
                bonus = salary * 0.35;
            }

            System.out.println("Annual Bonus: Rs. " + bonus);

        }else if(option == 3){
            System.out.print("Enter employee name: ");
            String name = input.next();
            System.out.print("Enter monthly salary: ");
            double salary = input.nextDouble();
            System.out.print("Enter number of years: ");
            int years = input.nextInt();

            if(salary < 50000 || years > 5){
                System.out.println("Not qualified for loan");
            }else{
                double interestRate = 0.15 / 12;
                int months = years * 12;

                double installment = salary * 0.60;

                double loanAmount = (installment * (1 - Math.pow(1 + interestRate, -months))) / interestRate;

                loanAmount = Math.round(loanAmount / 1000) * 1000;

                System.out.println("Maximum Loan Amount: Rs. " + loanAmount);
            }

        }else{
            System.out.println("Invalid option!");
        }
    }
}
