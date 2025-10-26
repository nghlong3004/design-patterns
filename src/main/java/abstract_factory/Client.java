package abstract_factory;

import abstract_factory.instance.Instance;
import abstract_factory.resource.AWSResourceFactory;
import abstract_factory.resource.ResourceFactory;
import abstract_factory.storage.Storage;

public class Client {

    private ResourceFactory factory;

    public Client(ResourceFactory factory){
        this.factory = factory;
    }

    public Instance createServer(Instance.Capacity capacity, int storageMib){
        Instance instance = factory.createInstance(capacity);
        Storage storage = factory.createStorage(storageMib);
        instance.attachStorage(storage);
        return instance;
    }

    public static void main(String[] args) {
        Client client = new Client(new AWSResourceFactory());
        Instance instance = client.createServer(Instance.Capacity.MICRO, 20480);
        instance.start();
        instance.stop();
    }
}
