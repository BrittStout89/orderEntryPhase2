//Brittany Romero, CIS406, Course Project Phase 2: Calculations of Data
package orderEntryPhase2;

import java.util.Scanner;

public class OrderEntryPhase2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter Item Number: ");
		String itemNumber = input.nextLine();
		
		System.out.print("Enter Item Description: ");
		String itemDescription = input.nextLine();
		
		System.out.print("Enter Item Price: ");
		double itemPrice = input.nextDouble();
		
		System.out.print("Enter Quantity Ordered: ");
		int quantity = input.nextInt();
		
		double grossAmount = itemPrice * quantity;
		
		System.out.print("Enter Tax Percentage: ");
		double taxPercent = input.nextDouble();
		double taxAmt = grossAmount * (taxPercent / 100);
		
		grossAmount = grossAmount + taxAmt;
		
		System.out.print("Enter Discount Percent: ");
		double discountPercent = input.nextDouble();
		double discountAmt = grossAmount * (discountPercent / 100);
		
		double netAmt = grossAmount - discountAmt;
		
		System.out.println("\nItem Number    Item Description    Item Price    Quantity    Tax %    Tax Amt    Gross Amt    Discount %    Discount Amt    Net Amt");
		System.out.println("----------     ---------------     ---------     --------     -----    ------    --------      ---------     ----------      ------");
		
		System.out.printf("%-14s %-19s $%-12.1f %-11d %-8.1f $%-10.1f %-12.1f %-13.1f $%-14.1f $%-7.1f\n",
				itemNumber, itemDescription, itemPrice, quantity, taxPercent, taxAmt, grossAmount, discountPercent, discountAmt, netAmt);
		
		input.close();

	}

}
