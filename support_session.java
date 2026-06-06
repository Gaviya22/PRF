import java.util.*;
class BillPrint{
	public static void main(String args[]){
		
		Scanner input = new Scanner(System.in);
		
		//System.out.println("==================================");
		//System.out.println("| \t Welcome To iMART \t |");
		//System.out.println("==================================");
		
		System.out.println("\n================================================================================== \n");
		System.out.println("__          __  _                            _          _ __  __            _");
		System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | |");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___  | |_ ___    _| \\  / | __ _ _ __| |_");
		System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ '_  \\ / _ \\ | __/ _ \\  | | |\\/| |/ _' | '__| __|");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || ( ) | | | |  | | (_| | |  | |_");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___| \\___\\___/  |_|_|  |_|\\__,_|_|   \\__| \n");
		System.out.println("\n================================================================================== \n");
		
		System.out.println();
		
		//Get User Phone_No
		System.out.print("Enter Customer Phone NO : ");
		String customerPhoneNo = input.nextLine();
		
		System.out.println();
		
		//Get User Name
		System.out.print("Enter Customer Name : ");
		String customerName = input.nextLine();
		
		System.out.println("\n================================================================================== \n");
		
		
		System.out.print("\nBasmathi Qty(Kg) : ");
		int basamthiQTY = input.nextInt();
				
		System.out.print("\nDhal Qty(Kg) : ");
		int dhalQTY = input.nextInt();
		
		System.out.print("\nSugar Qty(Kg) : ");
		int sugarQTY = input.nextInt();
		
		System.out.print("\nHighland Qty : ");
		int highlandQTY = input.nextInt();
		
		System.out.print("\nYoghurt Qty : ");
		int yoghurtQTY = input.nextInt();
		
		System.out.println();
		
		
		//Fix Price
		double basmathiPrice = 250.00;
		double dhalPrice = 180.00;
		double sugarPrice = 150.00;
		double highlandPrice = 1200.00;
		double yoghurtPrice = 300.00;
		//--------------------------
		
		//calculate item total price
		
		double basmathiTotal = basmathiPrice * basamthiQTY;
		double dhalTotal = dhalPrice * dhalQTY;
		double sugarTotal = sugarPrice * sugarQTY;
		double highlandTotal = highlandPrice * highlandQTY;
		double yoghurtTotal = yoghurtPrice * yoghurtQTY;
		//---------------------
		
		//Calculate Total
		double total = basmathiTotal + dhalTotal + sugarTotal + highlandTotal;
		
		//Calculate Discount;		
		double discount = total * 0.1;
		
		//calculate price
		double price = total - discount;
		
		System.out.println("+------------------------------------------------------------------+");
		System.out.println("|                 _   __   __           _____ _______              |"); 
		System.out.println("|                (_) |  \\ /  |    /\\   |  __ \\__   __|             |");
		System.out.println("|                 _  | \\   / |   /  \\  | |__) | | |                |");
		System.out.println("|                | | | |\\ /| |  / /\\ \\ |  _  /  | |                |");
		System.out.println("|                | | | |   | | / ____ \\| | \\ \\  | |                |");
		System.out.println("|                |_| |_|   |_|/_/    \\_\\_|  \\_\\ |_|                |");
		System.out.println("|                     225,Galle Road,Panadura.                     |");
		System.out.println("|                                                                  |");
		System.out.println("+------------------------------------------------------------------+");
		System.out.printf("|                            #Tel  :%-31s| \n",customerPhoneNo);
		System.out.printf("|                            #Name :%-31s| \n",customerName);
		System.out.println("+------------------------------------------------------------------+");
		System.out.println("|              |    QTY     |     Unit Price   |         Price     |");
		System.out.println("+------------------------------------------------------------------+");
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Basmathi" ,basamthiQTY, basmathiPrice, basmathiTotal);
		
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Dhal", dhalQTY, dhalPrice, dhalTotal);
		
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Sugar", sugarQTY, sugarPrice, sugarTotal);
		
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Highland", highlandQTY, highlandPrice, highlandTotal);
		
		System.out.printf ("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|\n","#Yoghurt", yoghurtQTY, yoghurtPrice, yoghurtTotal);
		
		System.out.println("+------------------------------------------------------------------+");
		
		System.out.printf("|                           |  Total          |    %-16.2f|\n",total);
		System.out.println("+--------------------------+-----------------+---------------------+");
		System.out.printf("|                           |  Discount(10%%)  |    %-16.2f|\n",discount);
		System.out.println("+--------------------------+-----------------+---------------------+");
		System.out.printf("|                           |  Price          |    %-16.2f|\n",price);
		System.out.println("+------------------------------------------------------------------+");
		
		System.out.println('\n');
		
		System.out.print("Enter Customer Cash amount : ");
		double cash = input.nextDouble();
		
		int change =(int) (cash - price);
		
		System.out.println('\n');
		
		System.out.println("+---------------------------+");
		System.out.printf("|  Net Amount  |   %9.2f|\n", price);
		System.out.println("+---------------------------+");
		System.out.printf("|    Cash      |   %9.2f|\n", cash);
		System.out.println("+---------------------------+");
		System.out.printf("|  Change      |   %-9d|\n", change);
		System.out.println("+---------------------------+");	
		
		System.out.println('\n');
		
	
		int r5000 = change / 5000;
		change = change % 5000;
		
		int r2000 = change / 2000;
		change = change % 2000;
		
		int r1000 = change / 1000;
		change = change % 1000;
		
		int r500 = change / 500;
		change = change % 500;
		
		int r100 = change / 100;
		change = change % 100;
		
		int r50 = change / 50;
		change = change % 50;
		
		int r20 = change / 20;
		change = change % 20;

		int r10 = change / 10;
		change = change % 10;
		
		int r5 = change / 5;
		change = change % 5;
		
		int r2 = change / 2;
		change = change % 2;
		
		int r1 = change % 2 ;
		
		int notes = r5000 + r2000 + r1000 + r500 + r100 + r50 + r20;
		int coins = r10 + r5 + r2 + r1;
		
		
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10s |\n","Value", "No");
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 5000", r5000);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 2000", r2000);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 1000", r1000);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 500", r500);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 100", r100);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 50", r50);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 20", r20);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 10", r10);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 5", r5);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 2", r2);
		System.out.println("+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |\n","Rs 1", r1);
		System.out.println("+---------------------------+");
		
		System.out.printf("| %-10s | %-10d  |\n","No of Notes", notes);
		System.out.println("+---------------------------+");
		
		System.out.printf("| %-10s | %-10d  |\n","No of Coins", coins);
		System.out.println("+---------------------------+");
		
		System.out.println('\n');
		
		System.out.println("--------------------------------------");
		System.out.println("    THANK YOU FOR SHOPPING WITH US    ");
		System.out.println("--------------------------------------");
		
	}
}
