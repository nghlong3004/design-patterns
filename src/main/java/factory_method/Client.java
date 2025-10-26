package factory_method;

import factory_method.creator.JSONMessageCreator;
import factory_method.creator.MessageCreator;
import factory_method.creator.TextMessageCreator;
import factory_method.message.Message;

public class Client {
    public static void main(String[] args) {
        printMessage(new JSONMessageCreator());
        printMessage(new TextMessageCreator());
    }

    private static void printMessage(MessageCreator messageCreator){
        Message message = messageCreator.createMessage();
        System.out.println(message);
    }
}
