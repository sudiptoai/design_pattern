package builder;

public class MessageBuilder {
    private MessageType messageType;
    private String content;
    private String sender;
    private String recipient;
    private boolean isDelivered;
    private long timestamp;

    public MessageType getMessageType() {
        return messageType;
    }

    public String getContent() {
        return content;
    }

    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public boolean isDelivered() {
        return isDelivered;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public MessageBuilder messageType(MessageType message){
        this.messageType = message;
        return this;
    }
    public MessageBuilder content(String content){
        this.content = content;
        return this;
    }
    public MessageBuilder sender(String sender){
        this.sender = sender;
        return this;
    }
    public MessageBuilder recipient(String recipient){
        this.recipient = recipient;
        return this;
    }
    public MessageBuilder isDelivered(boolean isDelivered){
        this.isDelivered = isDelivered;
        return this;
    }
    public MessageBuilder timeStamp(long timestamp){
        this.timestamp = timestamp;
        return this;
    }
    public Message build(){
        return new Message(this);
    }
}
