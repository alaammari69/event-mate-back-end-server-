import java.time.LocalDateTime;

import dao.FriendShipDAO;
import dao.NotificationDAO;
import dao.UserDAO;
import models.FriendShip;
import models.Notification;
import models.User;

public class Main {

	public static void main(String[] args) {
		//FriendShipDAO.addFriend(new FriendShip("ala", "bob", LocalDateTime.now().toString() ));
		//FriendShipDAO.deleteFriend("ala", "bob");
		
		// TODO Auto-generated method stub
		//UserDAO.updateUser(new User("samirsmayer", "123", "samir", "smayer", "samir123@gmail.com", "2008-05-05"));
		NotificationDAO.addNotification(new Notification(0, "ala", "test", true, LocalDateTime.now().toString()));
	}

}
