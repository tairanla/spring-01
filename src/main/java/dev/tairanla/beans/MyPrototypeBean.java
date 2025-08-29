package dev.tairanla.beans;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class MyPrototypeBean {
    private final String id;
    private LocalDateTime timestamp;

    public MyPrototypeBean() {
        this.id = UUID.randomUUID().toString();
        this.timestamp = LocalDateTime.now();
        System.out.println("MyPrototypeBean instance created");
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
