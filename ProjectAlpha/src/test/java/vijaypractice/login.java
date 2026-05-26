package vijaypractice;
import org.testng.annotations.Listeners;


import org.testng.annotations.Test;


import Base.Baseclass;
@Listeners(A.TestListners.class)
public class login extends Baseclass {
	
	@Test
	public void logintest() {
	  System.out.println("Execution Test");
		
	}
}
