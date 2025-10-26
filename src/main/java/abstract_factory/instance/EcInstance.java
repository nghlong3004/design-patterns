package abstract_factory.instance;

import abstract_factory.storage.Storage;

public class EcInstance implements Instance {

    public EcInstance(Capacity capacity){
        System.out.println("Created EcInstance");
    }

    @Override
    public void start() {
        System.out.println("EcInstance started");
    }

    @Override
    public void attachStorage(Storage storage) {
        System.out.println("Attached " + storage + " to EcInstance");
    }

    @Override
    public void stop() {
        System.out.println("EcInstance stopped");
    }

    @Override
    public String toString() {
        return "EcInstance{}";
    }
}
