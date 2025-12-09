package M2_ACTIVITY4;

public class M2_ACTIVITY4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Executable excel = new MSExcel();
		Executable word = new MSWord();
		
		runProgram(excel);
		runProgram(word);
		
		stopProgram(excel);
		stopProgram(word);
	}

	static void runProgram(Executable executableProgram)
	{
		executableProgram.run();
	}
	
	static void stopProgram(Executable executableProgram)
	{
		executableProgram.stop();
	}
}
