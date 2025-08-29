package dev.tairanla.beans;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton") // 可省略，默认就是 singleton
public class MySingletonBean {
    private final String id;
    private LocalDateTime timestamp;

    public MySingletonBean() {
        this.id = UUID.randomUUID().toString();
        System.out.println("MySingletonBean instance created");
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