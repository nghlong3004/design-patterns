package abstract_factory.resource;

import abstract_factory.instance.GoogleComputeEngineInstance;
import abstract_factory.instance.Instance;
import abstract_factory.storage.GoogleCloudStorage;
import abstract_factory.storage.Storage;

public class GoogleResourceFactory implements ResourceFactory{
    @Override
    public Instance createInstance(Instance.Capacity capacity) {
        return new GoogleComputeEngineInstance(capacity);
    }

    @Override
    public Storage createStorage(int capacityMib) {
        return new GoogleCloudStorage(capacityMib);
    }
}
