package M4_Activity3;

public class M4_Activity3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("=== ATM Balance INQUIRY SYSTEM ===");
		
        ATMTransaction atm = new ATMTransaction();
        
        System.out.println("--- Test Case 1: Valid Savings Account ---");
        atm.checkBalance("100123456", 15000.00);
        
        System.out.println("--- Test Case 2: Valid Checking Account ---");
        atm.checkBalance("200987654", 25000.00);
        
        System.out.println("--- Test Case 3: Invalid Account Number Format ---");
        atm.checkBalance("ABC12345", 15000.00);
        
        System.out.println("--- Test Case 4: Empty Account Number ---");
        atm.checkBalance("", 15000.00);
	}
}
