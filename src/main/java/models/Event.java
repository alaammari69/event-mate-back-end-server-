package models;

import java.io.Serializable;

public class Event implements Serializable{
    private static final long serialVersionUID = 1L;
	private long eventId;
    private String username;
    private String eventName;
    private String eventDatetime;  // use String or java.sql.Timestamp
    private String location;
    private String description;

    public Event(long eventId, String username, String eventName, String eventDatetime,
                 String location, String description) {
		        this.eventId = eventId;
		        this.username = username;
		        this.eventName = eventName;
		        this.eventDatetime = eventDatetime;
		        this.location = location;
		        this.description = description;
    }

    public long getEventId() { return eventId; }
    public String getUsername() { return username; }
    public String getEventName() { return eventName; }
    public String getEventDatetime() { return eventDatetime; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }

    public void setUsername(String username) { this.username = username; }
    public void setEventName(String eventName) { this.eventName = eventName; }
    public void setEventDatetime(String eventDatetime) { this.eventDatetime = eventDatetime; }
    public void setLocation(String location) { this.location = location; }
    public void setDescription(String description) { this.description = description; }

	@Override
	public String toString() {
		return "Event [eventId=" + eventId + ", username=" + username + ", eventName=" + eventName + ", eventDatetime="
				+ eventDatetime + ", location=" + location + ", description=" + description + "]";
	}
}
