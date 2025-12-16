package M2_ACTIVITY6;

public abstract class Vehicle {
	int numberOfWheels = 0;
	String brand = "";
	
	void startEngine()
	{
		System.out.println("Engine started!");
	}
	
	void destroy()
	{
		System.out.println("Vehicle has been destroyed!");
	}
}
