package models;

import java.io.Serializable;

public class FriendShip implements Serializable{
    private static final long serialVersionUID = 1L;
	private String user1;
    private String user2;
    private String createdAt;

    public FriendShip(String user1, String user2, String createdAt) {
        this.user1 = user1;
        this.user2 = user2;
        this.createdAt = createdAt;
    }

    public String getUser1() { return user1; }
    public String getUser2() { return user2; }
    public String getCreatedAt() { return createdAt; }

    public void setUser1(String user1) { this.user1 = user1; }
    public void setUser2(String user2) { this.user2 = user2; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

	@Override
	public String toString() {
		return "FriendShip [user1=" + user1 + ", user2=" + user2 + ", createdAt=" + createdAt + "]";
	}
    
}
