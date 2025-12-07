package ru.netology.repository;

import ru.netology.model.Post;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class PostRepository {

    private final Map<Long, Post> storage = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(0);

    public List<Post> all() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Post> getById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            long id = counter.incrementAndGet();
            Post newPost = new Post(id, post.getContent());
            storage.put(id, newPost);
            return newPost;
        } else {
            if (storage.containsKey(post.getId())) {
                storage.put(post.getId(), post);
                return post;
            } else {

                throw new NoSuchElementException("Ошибка, этот post не найден - " + post.getId());
            }
        }
    }

    public void removeById(long id) {
        storage.remove(id);
    }
}