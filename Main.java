package M2_ACTIVITY6;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Truck truck = new Truck();
		Car car = new Car();
		destroyVehicle(truck);
		destroyVehicle(car);
	}

	private static void destroyVehicle(Vehicle vehicle)
	{
		vehicle.destroy();
	}
}
