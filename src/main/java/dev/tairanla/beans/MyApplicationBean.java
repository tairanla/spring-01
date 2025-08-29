package dev.tairanla.beans;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.ApplicationScope;

import jakarta.servlet.ServletContext;

@Component
// @Scope(value = WebApplicationContext.SCOPE_APPLICATION) // 默认 proxyMode =
// ScopedProxyMode.TARGET_CLASS
@ApplicationScope
public class MyApplicationBean {
    private final String id;

    public MyApplicationBean(ServletContext context) {
        this.id = "application-" + context.hashCode() + "-" + this.hashCode();
        System.out.println("MyApplicationBean instance created");
    }

    public String getId() {
        return id;
    }
}
