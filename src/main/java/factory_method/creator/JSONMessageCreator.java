package factory_method.creator;

import factory_method.message.JSONMessage;
import factory_method.message.Message;

public class JSONMessageCreator extends MessageCreator{
    @Override
    public Message createMessage() {
        return new JSONMessage();
    }
}
