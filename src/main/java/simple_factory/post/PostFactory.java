package simple_factory.post;

public class PostFactory {

    public static Post createPost(String type){
        return switch (type){
            case "blog" -> new BlogPost();
            case "news" -> new NewPost();
            case "product" -> new ProductPost();
            default -> throw new IllegalArgumentException("Post type is unknow");
        };
    }

}
