package factory_method.creator;

import factory_method.message.Message;

public abstract class MessageCreator {
    public Message getMessage(){
        Message message = createMessage();
        message.addDefaultHeaders();
        message.encrypt();
        return message;
    }

    public abstract Message createMessage();
}
