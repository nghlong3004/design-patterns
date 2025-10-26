package singleton.eager_singleton;

public class EagerRegister {
    private static final EagerRegister INSTANCE = new EagerRegister();
    private EagerRegister(){
    }

    public static EagerRegister getInstance(){
        return INSTANCE;
    }

}
