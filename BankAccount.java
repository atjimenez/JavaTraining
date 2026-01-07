package M4_Activity1;

public class BankAccount {
	public String getAccountName(String accountNumber)
	{
		if (accountNumber == "ACC-001")
			return "Juan Dela Cruz";
		if (accountNumber == "ACC-002")
			return "Maria Santos";
		return null;
	}
}
