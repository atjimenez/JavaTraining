package M3_ACTIVITY2;
import java.util.Scanner;

public class MyApplication {
	static Scanner s;
	static Product p;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		p = new Product();
		s = new Scanner(System.in);
		startMenu();
		s.close();
	}

	public static void startMenu()
	{
		Boolean cont = true;
		while (cont)
		{
			System.out.print(Constants.mainMenu);
			System.out.print(">");
			String chosen = s.nextLine();
			
			switch (chosen)
			{
				case "1":
					search();
					break;
				case "2":
					add();
					break;
				case "3":
					print();
					break;
				case "4":
					cont = false;
					break;
				default:
					System.out.print(Constants.invalidInput);
					break;
			}
		}
	}
	
	public static void search()
	{
		System.out.print(Constants.enterProductName);
		String input = s.nextLine();
		p.search(input);
	}
	
	public static void add()
	{
		System.out.print(Constants.addProductName);
		String input = s.nextLine();
		p.add(input);
	}
	
	public static void print()
	{
		p.print();
	}
}
