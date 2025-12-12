package builder;

public class Client {
    public static void main() {

        Message newMessage = Message.builder()
                .messageType(MessageType.AUDIO)
                .content("hi")
                .sender("sud")
                .recipient("san")
                .isDelivered(true)
                .timeStamp(0)
                .build();
        System.out.println(newMessage.getSender()+"-"+newMessage.getContent());
    }
}
