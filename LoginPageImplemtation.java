package Demo;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginPageImplemtation {
	  
	
	
	@Test(dataProvider = "loginCredential")
public void method3(String username, String Passord)

{
	System.out.println(username + "  " + Passord);

}

//combination of Username and password
@DataProvider
public Object[][] loginCredential () {
	// username1, password1
	// username2, password2
	// username3, password3

	Object[][] data = new Object[3][2];
	// username1, password1
	data[0][0] = "username1";
	data[0][1] = "password1";

	// username2, password2
	data[1][0] = "username2";
	data[1][1] = "password2";

	// username3, password3
	data[2][0] = "username3";
	data[2][1] = "password3";
	return data;

}

}


