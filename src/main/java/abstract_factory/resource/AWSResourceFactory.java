package abstract_factory.resource;

import abstract_factory.instance.EcInstance;
import abstract_factory.instance.Instance;
import abstract_factory.storage.S3Storage;
import abstract_factory.storage.Storage;

public class AWSResourceFactory implements ResourceFactory{
    @Override
    public Instance createInstance(Instance.Capacity capacity) {
        return new EcInstance(capacity);
    }

    @Override
    public Storage createStorage(int capacityMib) {
        return new S3Storage(capacityMib);
    }
}
