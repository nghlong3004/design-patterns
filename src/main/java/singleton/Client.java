package singleton;

import singleton.eager_singleton.EagerRegister;
import singleton.lazy_singleton.LazyRegisterWithDCL;

public class Client {
    public static void main(String[] args) {
        EagerRegister register1 = EagerRegister.getInstance();
        EagerRegister register2 = EagerRegister.getInstance();

        LazyRegisterWithDCL lazySingleton1 = LazyRegisterWithDCL.getInstance();

    }
}
