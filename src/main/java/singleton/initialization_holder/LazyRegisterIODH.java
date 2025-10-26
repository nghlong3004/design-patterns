package singleton.initialization_holder;

public class LazyRegisterIODH {

    private LazyRegisterIODH(){
    }

    private static class RegistryHolder{
        static LazyRegisterIODH INSTANCE = new LazyRegisterIODH();
    }

    public static LazyRegisterIODH getInstance(){
        return RegistryHolder.INSTANCE;
    }

}
