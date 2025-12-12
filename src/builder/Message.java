package builder;

public class Message {
    private MessageType messageType;
    private String content;
    private String sender;
    private String recipient;
    private boolean isDelivered;
    private long timestamp;

    public Message(MessageBuilder messageBuilder) {
        this.messageType = messageBuilder.getMessageType();
        this.content = messageBuilder.getContent();
        this.sender = messageBuilder.getSender();
        this.recipient = messageBuilder.getRecipient();
        this.isDelivered = messageBuilder.isDelivered();
        this.timestamp = messageBuilder.getTimestamp();
    }

    public MessageType getMessageType(){
        return messageType;
    }
    public String getContent(){
        return content;
    }
    public String getSender(){
        return sender;
    }
    public String getRecipient(){
        return recipient;
    }
    public boolean isDelivered(){
        return isDelivered;
    }
    public long getTimestamp(){
        return timestamp;
    }

    public static MessageBuilder builder(){
        return new MessageBuilder();
    }
//    public static class MessageBuilder {
//        private MessageType messageType;
//        private String content;
//        private String sender;
//        private String recipient;
//        private boolean isDelivered;
//        private long timestamp;
//
//        public MessageBuilder messageType(MessageType message){
//            this.messageType = message;
//            return this;
//        }
//        public MessageBuilder content(String content){
//            this.content = content;
//            return this;
//        }
//        public MessageBuilder sender(String sender){
//            this.sender = sender;
//            return this;
//        }
//        public MessageBuilder recipient(String recipient){
//            this.recipient = recipient;
//            return this;
//        }
//        public MessageBuilder isDelivered(boolean isDelivered){
//            this.isDelivered = isDelivered;
//            return this;
//        }
//        public MessageBuilder timeStamp(long timestamp){
//            this.timestamp = timestamp;
//            return this;
//        }
//        public Message build(){
//            return new Message(this);
//        }
//    }
}
