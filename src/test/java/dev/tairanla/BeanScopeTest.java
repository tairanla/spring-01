package dev.tairanla;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import dev.tairanla.beans.MyPrototypeBean;
import dev.tairanla.beans.MySingletonBean;

@SpringBootTest
// @SpringBootTest(classes = { MySingletonBean.class, MyPrototypeBean.class })
class BeanScopeTest {
    @Autowired
    private ApplicationContext applicationContext;

    @Test
    public void testSingletonBean() {
        MySingletonBean bean1 = applicationContext.getBean(MySingletonBean.class);
        // 睡眠 1s
        try {
            // Thread.sleep(1000);
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {

        }
        MySingletonBean bean2 = applicationContext.getBean(MySingletonBean.class);
        assertEquals(bean1.getTimestamp(), bean2.getTimestamp()); // 时间戳一致
        assertSame(bean1, bean2); // singleton 每次获取的是同一个实例
    }

    @Test
    public void testPrototypeBean() {
        MyPrototypeBean bean1 = applicationContext.getBean(MyPrototypeBean.class);
        // 睡眠 1s
        try {
            // Thread.sleep(1000);
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {

        }
        MyPrototypeBean bean2 = applicationContext.getBean(MyPrototypeBean.class);
        assertNotEquals(bean1.getTimestamp(), bean2.getTimestamp()); // 时间戳不一致
        assertNotSame(bean1, bean2); // prototype 每次获取的是不同的实例
    }
}