package M3_ACTIVITY2;

import java.util.HashSet;

public class Product implements actions {
	HashSet<String> productSet;
	
	public Product()
	{
		productSet = new HashSet<String>();
		productSet.add("Laptop");
		productSet.add("Keyboard");
		productSet.add("Mobile");
		productSet.add("Charger");
		productSet.add("Usb");
	}
	
	@Override
	public void search(String productName)
	{
		if (productSet.contains(productName))
			System.out.println(Constants.productFound + productName + "\n\n");
    	else
    		System.out.println(Constants.productNotFound);
	}
    
	@Override
    public void add(String productName)
    {
		productSet.add(productName);
		System.out.print(Constants.productAdded + productName + "\n\n");
    }
	
	@Override
    public void print() {
    	System.out.println("All products:");

    	int i = 1;
        for (String p : productSet) {
            System.out.println(i++ + ". " + p);
        }
        
        System.out.print("\n\n");
    }
}
