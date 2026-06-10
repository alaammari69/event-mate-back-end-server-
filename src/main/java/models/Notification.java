package models;

import java.io.Serializable;

public class Notification implements Serializable{
    private static final long serialVersionUID = 1L;
	private long notificationId;
    private String username;
    private String message;
    private boolean isDisplayed;
    private String createdAt;

    public Notification(long notificationId, String username, String message, boolean isDisplayed, String createdAt) {
        this.notificationId = notificationId;
        this.username = username;
        this.message = message;
        this.isDisplayed = isDisplayed;
        this.createdAt = createdAt;
    }

    public long getNotificationId() { return notificationId; }
    public String getUsername() { return username; }
    public String getMessage() { return message; }
    public boolean isDisplayed() { return isDisplayed; }
    public String getCreatedAt() { return createdAt; }

    public void setUsername(String username) { this.username = username; }
    public void setMessage(String message) { this.message = message; }
    public void setDisplayed(boolean displayed) { isDisplayed = displayed; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

	@Override
	public String toString() {
		return "Notification [notificationId=" + notificationId + ", username=" + username + ", message=" + message
				+ ", isDisplayed=" + isDisplayed + ", createdAt=" + createdAt + "]";
	}
}
