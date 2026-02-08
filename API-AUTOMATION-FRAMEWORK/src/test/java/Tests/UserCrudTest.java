package Tests;

import org.testng.annotations.Test;
import Utils.UserApi;

public class UserCrudTest {

	@Test
	public void fullCrudFlow() {

	    UserApi api = new UserApi();

	    int userId = api.createUser();
	    System.out.println("Created ID: " + userId);

	    api.updateUser(userId, "Abdul Updated", "newPass123");
	    System.out.println("Updated");
	    api.deleteUser(userId);
	    System.out.println("Deleted");
	}

}







