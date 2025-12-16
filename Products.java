package M3_ACTIVITY1;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Products {
	public List<String> productList;
	public List<String> getProductList() {
		return productList;
	}


	public void setProductList(List<String> productList) {
		this.productList = productList;
	}


	public Products()
	{
		productList = new LinkedList<>(Arrays.asList(
				"Laptop","Mouse","Keyboard", "Monitor", "Printer"
				));
	}
	

    public void showProducts() {
        for(int i = 0; i < productList.size(); i++)
        {
        	System.out.println((i+1) + ". " + productList.get(i));
        }
    }

    public String findProduct(String productName)
    {
    	if (this.productList.contains(productName))
    		return "Product found: " + productName;
    	else
    		return "Product not found.";
    }
}
