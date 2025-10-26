package abstract_factory.instance;

import abstract_factory.storage.Storage;

public interface Instance {
    enum Capacity{MICRO, SMALL, LARGE}

    void start();

    void attachStorage(Storage storage);

    void stop();
}
