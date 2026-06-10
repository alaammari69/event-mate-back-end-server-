package models;

import java.io.Serializable;

public class ChatMessage implements Serializable{
    private static final long serialVersionUID = 1L;
	private long messageId;
    private String senderUsername;
    private String receiverUsername;
    private String message;
    private String messageDatetime;

    public ChatMessage(long messageId, String senderUsername, String receiverUsername, String message, String messageDatetime) {
        this.messageId = messageId;
        this.senderUsername = senderUsername;
        this.receiverUsername = receiverUsername;
        this.message = message;
        this.messageDatetime = messageDatetime;
    }

    public long getMessageId() { return messageId; }
    public String getSenderUsername() { return senderUsername; }
    public String getReceiverUsername() { return receiverUsername; }
    public String getMessage() { return message; }
    public String getMessageDatetime() { return messageDatetime; }

    public void setSenderUsername(String senderUsername) { this.senderUsername = senderUsername; }
    public void setReceiverUsername(String receiverUsername) { this.receiverUsername = receiverUsername; }
    public void setMessage(String message) { this.message = message; }
    public void setMessageDatetime(String messageDatetime) { this.messageDatetime = messageDatetime; }

	@Override
	public String toString() {
		return "ChatMessage [messageId=" + messageId + ", senderUsername=" + senderUsername + ", receiverUsername="
				+ receiverUsername + ", message=" + message + ", messageDatetime=" + messageDatetime + "]";
	}
}
