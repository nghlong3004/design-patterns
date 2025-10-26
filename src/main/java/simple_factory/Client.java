package simple_factory;

import simple_factory.post.Post;
import simple_factory.post.PostFactory;

public class Client {
    public static void main(String[] args) {
        Post post = PostFactory.createPost("blog");
        System.out.println(post);

    }
}
