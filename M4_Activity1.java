package M4_Activity1;

public class M4_Activity1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("=== Bank Account Name Display ===");
		System.out.println("Looking up account: ACC-001");
		testCase("ACC-001");
		System.out.println("Looking up account: ACC-002");
		testCase("ACC-002");
		System.out.println("Looking up account: ACC-003");
		testCase("ACC-003");
		
		System.out.println("=== Program completed successfully! ===");
	}

	public static void testCase(String accountNumber)
	{
		try
		{
			BankAccount b = new BankAccount();
			String output = b.getAccountName(accountNumber);
			System.out.println("Account holder: " + output.toUpperCase());
		}
		catch (NullPointerException e)
		{
			System.out.println("Error: Account not found!");
		}
	}
}
