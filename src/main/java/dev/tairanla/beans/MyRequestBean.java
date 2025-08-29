package dev.tairanla.beans;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import jakarta.servlet.http.HttpServletRequest;

@Component
// @Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode =
// ScopedProxyMode.TARGET_CLASS)
@RequestScope // 使用 @RequestScope 替换 @Scope(value = WebApplicationContext.SCOPE_REQUEST,
              // proxyMode = ScopedProxyMode.TARGET_CLASS)
public class MyRequestBean {
    private final String id;

    public MyRequestBean(HttpServletRequest request) {
        this.id = request.getRequestURI() + "-" + this.hashCode();
        System.out.println("MyRequestBean instance created");
    }

    public String getId() {
        return id;
    }
}
