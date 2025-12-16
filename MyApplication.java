package M3_ACTIVITY1;
import java.util.Scanner;
public class MyApplication {

	public static void main(String[] args) {
		 Scanner s = new Scanner(System.in);
		 Products p = new Products();
		 
		 System.out.println("All products:");
		 p.showProducts();
		 
		 p.productList.add("Webcam");
		 p.productList.remove("Mouse");
		 
		 System.out.println("\nAfter adding and removing products:");
		 p.showProducts();
		 
		 System.out.print("\nEnter product name to search: ");
		 String productName = s.nextLine();
		 
		 System.out.print(p.findProduct(productName));
		 s.close();
	}

}
