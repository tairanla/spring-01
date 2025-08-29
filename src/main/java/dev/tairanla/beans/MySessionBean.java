package dev.tairanla.beans;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import jakarta.servlet.http.HttpSession;

@Component
// @Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode =
// ScopedProxyMode.TARGET_CLASS)
@SessionScope
public class MySessionBean {
    private final String id;

    public MySessionBean(HttpSession session) {
        this.id = session.getId() + "-" + this.hashCode();
        System.out.println("MySessionBean instance created");
    }

    public String getId() {
        return id;
    }
}