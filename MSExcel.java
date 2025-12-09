package M2_ACTIVITY4;

public class MSExcel implements Executable {
	private final String programName = "MS Excel";
	public void run()
	{
		System.out.println("Opening " + this.programName + "...");
	}
	
	public void stop()
	{
		System.out.println("Stopping " + this.programName + "...");
	}
}
