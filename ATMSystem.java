package M4_Activity2;

public class ATMSystem {
	double[] accounts = {10000,15000,20000};
	
	public void processWithdrawal(String accountIndex, String amountInput)
	{
		try
		{
			double balance = accounts[Integer.parseInt(accountIndex)];
			System.out.println("Current Balance: " + balance);
			System.out.println("Withdrawal: " + Double.parseDouble(amountInput));
			if (Double.parseDouble(amountInput) > balance)
				System.out.println("Insuficient funds!\nCannot withdraw P" + Double.parseDouble(amountInput) + "\n");
			else
			{
				double newBalance = balance - Double.parseDouble(amountInput);
				accounts[Integer.parseInt(accountIndex)] = newBalance;
				System.out.println("New Balance: P" + newBalance);
				System.out.println("Withdrawal successful!\n");
			}
		}
		catch (NumberFormatException e)
		{
			System.out.println("Error: Invalid Input!\nPlease enter valid numbers.\n");
		}
		catch (ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Error: Account not found\nInvalid Account index.\n");
		}
		catch (Exception e)
		{
			System.out.println("Transaction failed");
		}
	}
}
