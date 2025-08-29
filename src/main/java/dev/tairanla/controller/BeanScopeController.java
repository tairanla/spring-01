package dev.tairanla.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.tairanla.beans.MyApplicationBean;
import dev.tairanla.beans.MyPrototypeBean;
import dev.tairanla.beans.MyRequestBean;
import dev.tairanla.beans.MySessionBean;
import dev.tairanla.beans.MySingletonBean;

@RestController
public class BeanScopeController {
    @Autowired
    private ApplicationContext applicationContext;

    // 打开浏览器，访问 http://localhost:8080/beans，并刷新
    // 每次刷新都会生成新的 Request Bean ID，但 Session Bean ID 保持不变
    // 注意：直接使用 curl http://localhost:8080/beans 是没有持久化 Session 的，
    // 所以每次请求都会创建新的 Session， Session ID 也会改变
    @GetMapping(value = "/beans", produces = MediaType.TEXT_PLAIN_VALUE)
    public String beans() {
        MySingletonBean mySingletonBean = applicationContext.getBean(MySingletonBean.class);
        MyPrototypeBean myPrototypeBean = applicationContext.getBean(MyPrototypeBean.class);
        MyRequestBean myRequestBean = applicationContext.getBean(MyRequestBean.class);
        MySessionBean mySessionBean = applicationContext.getBean(MySessionBean.class);
        MyApplicationBean myApplicationBean = applicationContext.getBean(MyApplicationBean.class);
        String[] beans = {
                "Singleton Bean ID: " + mySingletonBean.getId(),
                "Prototype Bean ID: " + myPrototypeBean.getId(),
                "Request Bean ID: " + myRequestBean.getId(),
                "Session Bean ID: " + mySessionBean.getId(),
                "Application Bean ID: " + myApplicationBean.getId()
        };
        return String.join(System.lineSeparator(), beans);
    }
}
