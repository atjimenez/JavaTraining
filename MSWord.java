package M2_ACTIVITY4;

public class MSWord implements Executable {
	private final String programName = "MS Word";
	public void run()
	{
		System.out.println("Opening " + this.programName + "...");
	}
	
	public void stop()
	{
		System.out.println("Stopping " + this.programName + "...");
	}
}
