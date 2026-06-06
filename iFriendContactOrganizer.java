import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class iFriendContactOrganizer {

    static Scanner input = new Scanner(System.in);

    static String[] contactIds = new String[100];
    static String[] names = new String[100];
    static String[] phoneNumbers = new String[100];
    static String[] companies = new String[100];
    static double[] salaries = new double[100];
    static String[] birthdays = new String[100];

    static int count = 0;

    public static void main(String[] args) {

        while (true) {
            homePage();
        }
    }

    public static void homePage() {

        System.out.println(" /$$ /$$$$$$$$ /$$$$$$$  /$$$$$$ /$$$$$$$$ /$$   /$$ /$$$$$$$ ");
        System.out.println("|__/| $$_____/| $$__  $$|_  $$_/| $$_____/| $$$ | $$| $$__  $$");
        System.out.println(" /$$| $$      | $$  \\ $$  | $$  | $$      | $$$$| $$| $$  \\ $$");
        System.out.println("| $$| $$$$$   | $$$$$$$/  | $$  | $$$$$   | $$ $$ $$| $$  | $$");
        System.out.println("| $$| $$__/   | $$__  $$  | $$  | $$__/   | $$  $$$$| $$  | $$");
        System.out.println("| $$| $$      | $$  \\ $$  | $$  | $$      | $$\\  $$$| $$  | $$");
        System.out.println("| $$| $$      | $$  | $$ /$$$$$$| $$$$$$$$| $$ \\  $$| $$$$$$$/");
        System.out.println("|__/|__/      |__/  |__/|______/|________/|__/  \\__/|_______/ ");
        System.out.println("");
        System.out.println("  ____            _               _            ___                        _              ");
        System.out.println(" / ___|___  _ __ | |_ __ _  ___ _| |_ ___     / _ \\ _ __ __ _  __ _ _ __ (_)_______ _ __ ");
        System.out.println("| |   / _ \\| '_ \\| __/ _` |/ __|_   _/ __|   | | | | '__/ _` |/ _` | '_ \\| |_  / _ \\ '__|");
        System.out.println("| |__| (_) | | | | || (_| | (__  |_| \\__ \\   | |_| | | | (_| | (_| | | | | |/ /  __/ |   ");
        System.out.println(" \\____\\___/|_| |_|\\__\\__,_|\\___|     |___/    \\___/|_|  \\__, |\\__,_|_| |_|_/___\\___|_|   ");
        System.out.println("                                                         |___/                            ");
        System.out.println("\n==========================================================================================");
        System.out.println("\n[1] Add Contacts");
        System.out.println("\n[2] Update Contacts");
        System.out.println("\n[3] Delete Contacts");
        System.out.println("\n[4] Search Contacts");
        System.out.println("\n[5] List Contacts");
        System.out.println("\n[6] Exit");

        System.out.print("\nEnter an option to continue -> ");
        int option = input.nextInt();
        input.nextLine();

        switch (option) {
            case 1:
                addContact();
                break;
            case 2:
                updateContact();
                break;
            case 3:
                deleteContact();
                break;
            case 4:
                searchContact();
                break;
            case 5:
                listContacts();
                break;
            case 6:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid Option...");
        }
    }

    public static String generateContactId() {
        return String.format("C%04d", count + 1);
    }

    public static boolean isValidPhoneNumber(String phone) {

        if (phone.length() != 10) {
            return false;
        }

        if (phone.charAt(0) != '0') {
            return false;
        }

        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    public static boolean isValidBirthday(String birthday) {

        try {
            LocalDate birthDate = LocalDate.parse(birthday);
            LocalDate today = LocalDate.now();

            if (birthDate.isAfter(today)) {
                return false;
            }

            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // ================= ADD CONTACT =================

    public static void addContact() {

        while (true) {

            System.out.println("\n============= ADD CONTACT =============");

            String id = generateContactId();

            System.out.println("Contact ID : " + id);

            System.out.print("Name : ");
            String name = input.nextLine();

            String phone;

            while (true) {

                System.out.print("Phone Number : ");
                phone = input.nextLine();

                if (isValidPhoneNumber(phone)) {
                    break;
                }

                System.out.println("Invalid Phone Number...");
            }

            System.out.print("Company : ");
            String company = input.nextLine();

            double salary;

            while (true) {

                System.out.print("Salary : ");
                salary = input.nextDouble();
                input.nextLine();

                if (salary > 0) {
                    break;
                }

                System.out.println("Invalid Salary...");
            }

            String birthday;

            while (true) {

                System.out.print("Birthday (YYYY-MM-DD) : ");
                birthday = input.nextLine();

                if (isValidBirthday(birthday)) {
                    break;
                }

                System.out.println("Invalid Birthday...");
            }

            contactIds[count] = id;
            names[count] = name;
            phoneNumbers[count] = phone;
            companies[count] = company;
            salaries[count] = salary;
            birthdays[count] = birthday;

            count++;

            System.out.println("\nContact Added Successfully...");

            System.out.print("Do you want to add another contact (Y/N) : ");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("N")) {
                break;
            }
        }
    }

    // ================= SEARCH INDEX =================

    public static int searchIndex(String value) {

        for (int i = 0; i < count; i++) {

            if (phoneNumbers[i].equals(value) ||
                    names[i].equalsIgnoreCase(value)) {

                return i;
            }
        }

        return -1;
    }

    // ================= SEARCH CONTACT =================

    public static void searchContact() {

        System.out.println("\n============= SEARCH CONTACT =============");

        System.out.print("Enter Name or Phone Number : ");
        String value = input.nextLine();

        int index = searchIndex(value);

        if (index == -1) {
            System.out.println("Contact Not Found...");
            return;
        }

        displayContact(index);
    }

    // ================= DISPLAY CONTACT =================

    public static void displayContact(int index) {

        System.out.println("\nContact ID : " + contactIds[index]);
        System.out.println("Name       : " + names[index]);
        System.out.println("Phone      : " + phoneNumbers[index]);
        System.out.println("Company    : " + companies[index]);
        System.out.println("Salary     : " + salaries[index]);
        System.out.println("Birthday   : " + birthdays[index]);
    }

    // ================= UPDATE CONTACT =================

    public static void updateContact() {

        while (true) {

            System.out.println("\n============= UPDATE CONTACT =============");

            System.out.print("Enter Name or Phone Number : ");
            String value = input.nextLine();

            int index = searchIndex(value);

            if (index == -1) {
                System.out.println("Contact Not Found...");
                return;
            }

            displayContact(index);

            System.out.println("\nWhat do you want to update?");
            System.out.println("[1] Name");
            System.out.println("[2] Phone Number");
            System.out.println("[3] Company");
            System.out.println("[4] Salary");

            System.out.print("Enter Option : ");
            int option = input.nextInt();
            input.nextLine();

            switch (option) {

                case 1:
                    System.out.print("Enter New Name : ");
                    names[index] = input.nextLine();
                    break;

                case 2:

                    while (true) {

                        System.out.print("Enter New Phone Number : ");
                        String newPhone = input.nextLine();

                        if (isValidPhoneNumber(newPhone)) {
                            phoneNumbers[index] = newPhone;
                            break;
                        }

                        System.out.println("Invalid Phone Number...");
                    }

                    break;

                case 3:
                    System.out.print("Enter New Company : ");
                    companies[index] = input.nextLine();
                    break;

                case 4:

                    while (true) {

                        System.out.print("Enter New Salary : ");
                        double newSalary = input.nextDouble();
                        input.nextLine();

                        if (newSalary > 0) {
                            salaries[index] = newSalary;
                            break;
                        }

                        System.out.println("Invalid Salary...");
                    }

                    break;

                default:
                    System.out.println("Invalid Option...");
            }

            System.out.println("Contact Updated Successfully...");

            System.out.print("Do you want to update another contact (Y/N) : ");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("N")) {
                break;
            }
        }
    }

    // ================= DELETE CONTACT =================

    public static void deleteContact() {

        while (true) {

            System.out.println("\n============= DELETE CONTACT =============");

            System.out.print("Enter Name or Phone Number : ");
            String value = input.nextLine();

            int index = searchIndex(value);

            if (index == -1) {
                System.out.println("Contact Not Found...");
                return;
            }

            displayContact(index);

            System.out.print("\nDo you want to delete this contact? (Y/N) : ");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("Y")) {

                for (int i = index; i < count - 1; i++) {

                    contactIds[i] = contactIds[i + 1];
                    names[i] = names[i + 1];
                    phoneNumbers[i] = phoneNumbers[i + 1];
                    companies[i] = companies[i + 1];
                    salaries[i] = salaries[i + 1];
                    birthdays[i] = birthdays[i + 1];
                }

                count--;

                System.out.println("Contact Deleted Successfully...");
            }

            System.out.print("Do you want to delete another contact (Y/N) : ");
            String again = input.nextLine();

            if (again.equalsIgnoreCase("N")) {
                break;
            }
        }
    }

    // ================= LIST CONTACTS =================

    public static void listContacts() {

        System.out.println("\n============= LIST CONTACTS =============");

        System.out.println("[1] Sort by Name");
        System.out.println("[2] Sort by Salary");
        System.out.println("[3] Sort by Birthday");

        System.out.print("Enter Option : ");
        int option = input.nextInt();
        input.nextLine();

        switch (option) {

            case 1:
                sortByName();
                break;

            case 2:
                sortBySalary();
                break;

            case 3:
                sortByBirthday();
                break;

            default:
                System.out.println("Invalid Option...");
        }
    }

    // ================= SORT BY NAME =================

    public static void sortByName() {

        for (int i = 0; i < count - 1; i++) {

            for (int j = 0; j < count - i - 1; j++) {

                if (names[j].compareToIgnoreCase(names[j + 1]) > 0) {
                    swap(j, j + 1);
                }
            }
        }

        displayAllContacts();
    }

    // ================= SORT BY SALARY =================

    public static void sortBySalary() {

        for (int i = 0; i < count - 1; i++) {

            for (int j = 0; j < count - i - 1; j++) {

                if (salaries[j] > salaries[j + 1]) {
                    swap(j, j + 1);
                }
            }
        }

        displayAllContacts();
    }

    // ================= SORT BY BIRTHDAY =================

    public static void sortByBirthday() {

        for (int i = 0; i < count - 1; i++) {

            for (int j = 0; j < count - i - 1; j++) {

                if (birthdays[j].compareTo(birthdays[j + 1]) > 0) {
                    swap(j, j + 1);
                }
            }
        }

        displayAllContacts();
    }

    // ================= SWAP =================

    public static void swap(int a, int b) {

        String tempId = contactIds[a];
        contactIds[a] = contactIds[b];
        contactIds[b] = tempId;

        String tempName = names[a];
        names[a] = names[b];
        names[b] = tempName;

        String tempPhone = phoneNumbers[a];
        phoneNumbers[a] = phoneNumbers[b];
        phoneNumbers[b] = tempPhone;

        String tempCompany = companies[a];
        companies[a] = companies[b];
        companies[b] = tempCompany;

        double tempSalary = salaries[a];
        salaries[a] = salaries[b];
        salaries[b] = tempSalary;

        String tempBirthday = birthdays[a];
        birthdays[a] = birthdays[b];
        birthdays[b] = tempBirthday;
    }

    // ================= DISPLAY ALL =================

    public static void displayAllContacts() {

        System.out.println("\n============================================================");

        for (int i = 0; i < count; i++) {

            System.out.println("Contact ID : " + contactIds[i]);
            System.out.println("Name       : " + names[i]);
            System.out.println("Phone      : " + phoneNumbers[i]);
            System.out.println("Company    : " + companies[i]);
            System.out.println("Salary     : " + salaries[i]);
            System.out.println("Birthday   : " + birthdays[i]);

            System.out.println("============================================================");
        }
    }
}
