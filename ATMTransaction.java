package M4_Activity3;

import java.time.LocalDate;
import java.util.Arrays;
import java.time.format.DateTimeFormatter;

public class ATMTransaction {
	int[] accounts = {100123456,200987654};
	
	public void checkBalance(String accountNumber, double balance)
	{
		try
		{
			System.out.println("Processing balance inquiry...");
			int acctNo = Arrays.binarySearch(accounts, Integer.parseInt(accountNumber));
			
			if (acctNo >= 0)
			{
				char accountType = accountNumber.charAt(0);
				if (accountType == '1')
					System.out.println("AccountType: Savings");
				else if (accountType == '2')
					System.out.println("AccountType: Checking");
				else System.out.println("AccountType: Unknown");
				
				System.out.println("Account number: " + accountNumber);
				System.out.println("Current Balance: ₱" + balance);
				System.out.println("Balance inquiry successful!");
			}
		}
		catch (NumberFormatException e)
		{
			System.out.println("Error: Invalid account number format!\nAccount number must be numeric.");
		}
		catch (StringIndexOutOfBoundsException e)
		{
			System.out.println("Error: Invalid account number is empty or invalid!\n");
		}
		finally
		{
			System.out.println("\n========== RECEIPT ==========");
			System.out.println("Transaction Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM d, yyyy")));
			System.out.println("Transaction Type: Balance Inquiry");
			System.out.println("ATM Location: Main Branch");
			System.out.println("Thank you for banking with us!");
			System.out.println("==============================\n");
		}
	}
}
