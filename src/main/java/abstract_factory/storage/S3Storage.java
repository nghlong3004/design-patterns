package abstract_factory.storage;

public class S3Storage implements Storage {

    public S3Storage(int capacityInMib){
        System.out.println("Allocated " + capacityInMib + " on S3 Storage");
    }

    @Override
    public String getId() {
        return "s3storage";
    }

    @Override
    public String toString() {
        return "S3Storage";
    }
}
