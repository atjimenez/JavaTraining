package M4_Activity2;

public class M4_Activity2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ATMSystem a = new ATMSystem();
		
		System.out.println("=== ATM Withdrawal System ===");
		
		System.out.println("--- Test 1: Valid Withdrawal ---");
		System.out.println("Account=1, Amount=5000");
		a.processWithdrawal("1", "5000");
		
		System.out.println("--- Test 2: Invalid Account Index ---");
		System.out.println("Account=abc, Amount=5000");
		a.processWithdrawal("abc", "5000");
		
		System.out.println("--- Test 3: Accoutn Not Found ---");
		System.out.println("Account=10, Amount=5000");
		a.processWithdrawal("10", "5000");
		
		System.out.println("--- Test 4: Insufficient Funds ---");
		System.out.println("Account=1, Amount=20000");
		a.processWithdrawal("1", "20000");
		
		System.out.println("=== All tests completed! ===");
	}

}
