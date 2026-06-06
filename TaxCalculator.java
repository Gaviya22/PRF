import java.util.*;
class TaxCalculator{
    static Scanner input = new Scanner(System.in);

    // ---------------- MAIN MENU ----------------
    public static void main(String args[]){
        while (true){
            System.out.println("\n===== TAX CALCULATOR =====");
            System.out.println("1. Rent Tax");
            System.out.println("2. Bank Interest Tax");
            System.out.println("3. Dividend Tax");
            System.out.println("4. Payable Tax");
            System.out.println("5. Income Tax");
            System.out.println("6. SSCL Tax");
            System.out.println("7. Exit");

            System.out.print("Select option: ");
            int choice = input.nextInt();

            switch (choice){
                case 1: rentTax(); break;
                case 2: bankTax(); break;
                case 3: dividendTax(); break;
                case 4: payableTax(); break;
                case 5: incomeTax(); break;
                case 6: ssclTax(); break;
                case 7: System.exit(0);
                default: System.out.println("Invalid Option!");
            }
        }
    }

    // ---------------- VALID INPUT ----------------
    public static double getValidAmount(){
        double value;
        do{
            System.out.print("Enter amount: ");
            value = input.nextDouble();
            if (value <= 0) {
                System.out.println("Invalid! Enter positive value.");
            }
        }while (value <= 0);
        return value;
    }

    // ---------------- RENT TAX ----------------
    public static void rentTax(){
        double amount = getValidAmount();

        if (amount <= 100000) {
            System.out.println("No Rent Tax...");
        }else{
            double tax = (amount - 100000) * 0.10;
            System.out.println("Rent Tax: " + tax);
        }
    }

    // ---------------- BANK TAX ----------------
    public static void bankTax(){
        double amount = getValidAmount();
        double tax = amount * 0.05;
        System.out.println("Bank Interest Tax: " + tax);
    }

    // ---------------- DIVIDEND TAX ----------------
    public static void dividendTax(){
        double amount = getValidAmount();

        if (amount <= 100000){
            System.out.println("No Dividend Tax...");
        }else{
            double tax = (amount - 100000) * 0.14;
            System.out.println("Dividend Tax: " + tax);
        }
    }

    // ---------------- PAYABLE TAX ----------------
    public static void payableTax(){
        double salary = getValidAmount();
        double tax = 0;

        if (salary > 100000){
            double taxable = salary - 100000;

            if (taxable > 41667){
                tax += 41667 * 0.06;
                taxable -= 41667;
            } else{
                tax += taxable * 0.06;
                taxable = 0;
            }

            if (taxable > 0){
                if (taxable > 41667){
                    tax += 41667 * 0.12;
                    taxable -= 41667;
                } else{
                    tax += taxable * 0.12;
                    taxable = 0;
                }
            }
        }

        System.out.println("Payable Tax: " + tax);
    }

    // ---------------- INCOME TAX ----------------
    public static void incomeTax(){
        double income = getValidAmount();
        double tax = 0;

        if (income > 1200000){
            double taxable = income - 1200000;

            if (taxable > 500000){
                tax += 500000 * 0.06;
                taxable -= 500000;
            }else{
                tax += taxable * 0.06;
                taxable = 0;
            }

            if (taxable > 0){
                if (taxable > 500000){
                    tax += 500000 * 0.12;
                    taxable -= 500000;
                }else{
                    tax += taxable * 0.12;
                    taxable = 0;
                }
            }
        }

        System.out.println("Income Tax: " + tax);
    }

    // ---------------- SSCL TAX ----------------
    public static void ssclTax(){
        double value = getValidAmount();

        double saleTax = value * 0.025;
        double newValue = value + saleTax;

        double vat = newValue * 0.15;

        double totalTax = saleTax + vat;

        System.out.println("SSCL Tax: " + totalTax);
    }
}
