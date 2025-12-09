package M2_ACTIVITY5;

public abstract class Program {
	
	private String name;
	private boolean isRunning = false;
	
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setRunning(boolean isRunning) {
		this.isRunning = isRunning;
	}

	public Program() {
		
	}
	
	public Program(String name) {
		this.name = name;
	}
	
	abstract void run();
	abstract void stop();
	
	public Boolean getIsRunning()
	{
		return this.isRunning;
	}
}
