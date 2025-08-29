package dev.tairanla.beans;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class MyWebSocketBean {
    private String id;

    public MyWebSocketBean() {
        this.id = "websocket-" + this.hashCode();
        System.out.println("MyWebSocketBean instance created");
    }

    public String getId() {
        return id;
    }
}
