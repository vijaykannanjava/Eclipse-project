package vijaypractice;
import java.io.IOException;

import Base.Baseclass;
import Utilities.ScreenShotUtilities;
public class screenshot extends Baseclass {
	
	public void logintest() throws Exception {
		ScreenShotUtilities su = new ScreenShotUtilities();
		su.takesscreenshot(driver);
	}

}
