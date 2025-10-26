package factory_method.creator;

import factory_method.message.JSONMessage;
import factory_method.message.Message;
import factory_method.message.TextMessage;

public class TextMessageCreator extends MessageCreator{
    @Override
    public Message createMessage() {
        return new TextMessage();
    }
}
