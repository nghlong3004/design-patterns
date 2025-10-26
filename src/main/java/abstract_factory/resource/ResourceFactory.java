package abstract_factory.resource;

import abstract_factory.instance.Instance;
import abstract_factory.storage.Storage;

public interface ResourceFactory {

    Instance createInstance(Instance.Capacity capacity);

    Storage createStorage(int capacityMib);

}
