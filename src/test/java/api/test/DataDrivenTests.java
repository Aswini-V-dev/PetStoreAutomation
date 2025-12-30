package api.test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.dataproviders;
import io.restassured.response.Response;

public class DataDrivenTests {

	@Test(priority=1, dataProvider = "Data", dataProviderClass=dataproviders.class)
	public void testPostUser(String userID, String userName, String fname, String lname, String useremail, String pwd, String ph)
	{
		User userPayload = new User();
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(userName);
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setEmail(useremail);
		userPayload.setPassword(pwd);
		userPayload.setPhone(ph);
		
		Response response =UserEndpoints.createUser(userPayload);
		//response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		//System.out.println(response.body());
	}
	
	@Test(priority=2, dataProvider = "Usernames", dataProviderClass=dataproviders.class)
	public void testDeleteUser( String userName)
	{
		
		
		Response response =UserEndpoints.deleteUser(userName);
		//response.then().log().all();
		AssertJUnit.assertEquals(response.getStatusCode(), 200);
		
	}
}
