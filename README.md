# Spring 01

## 创建项目

```bash
mkdir spring-01/src/main/java/dev/tairanla && cd spring-01
touch pom.xml
```

将以下配置内容写入 `pom.xml` 文件：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>

	<groupId>com.example</groupId>
	<artifactId>myproject</artifactId>
	<version>0.0.1-SNAPSHOT</version>

	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>3.5.5</version>
	</parent>

	<!-- Additional lines to be added here... -->

</project>
```

## 添加 pring Boot Web 依赖

编辑 `pom.xml` 文件，添加依赖：

```xml
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
    </dependencies>
```

查看当前项目依赖项：

```bash
mvn dependency:tree
```

## Hello World 示例

创建一个简单的 REST 控制器，返回 "Hello, World!" 消息。

在 `src/main/java/dev/tairanla` 目录下创建一个名为 `HelloController.java` 的文件，内容如下：

```java
package dev.tairanla;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class MyApplication {

	@RequestMapping("/")
	String home() {
		return "Hello World!";
	}

	public static void main(String[] args) {
		SpringApplication.run(MyApplication.class, args);
	}

}
```

运行：

```bash
mvn spring-boot:run
```

## 创建可执行 JAR 文件

要创建可执行 JAR 文件，需要将 `spring-boot-maven-plugin` 添加到 `pom.xml` 文件中，配置如下：

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
        </plugin>
    </plugins>
</build>
```

打包：

```bash
mvn clean package
```

以上命令成功运行的话，会在 `target` 目录下生成一个可执行的 JAR 文件，文件名为 `myproject-0.0.1-SNAPSHOT.jar`。

现在可以使用 `java -jar` 命令来运行这个 JAR 文件：

```bash
java -jar target/myproject-0.0.1-SNAPSHOT.jar
```

## Bean Scope

Bean 是 Spring 容器管理的对象，具有以下作用域：

1. Singleton（单例）：默认作用域，整个 Spring Ioc 容器中只会存在一个 Bean 实例。
2. Prototype（原型）：每次请求都会创建一个新的 Bean 实例。
3. Request（请求）：在 Web 应用中，每个 HTTP 请求都会创建一个新的 Bean 实例。
4. Session（会话）：在 Web 应用中，每个 HTTP 会话都会创建一个新的 Bean 实例。
5. Application（应用）：在 Web 应用中，整个 ServletContext 范围内只会存在一个 Bean 实例。
6. WebSocket（WebSocket）：在 WebSocket 连接中，每个连接都会创建一个新的 Bean 实例。

Singleton Bean 最佳实践：

- 无状态：尽可能让你的 Singleton Bean 无状态，有状态的 Singleton 会导致与共享状态相关的难以调试的问题，尤其是在多线程环境中。
- 线程安全：如果你的 Singleton Bean 需要维护状态，确保它是线程安全的，因为 Singleton Bean 是跨线程共享的。
- 延迟初始化：考虑使用懒加载（Lazy Initialization）来延迟 Bean 的创建，只有在真正需要时才创建实例，否则 Spring Bean 在启动过程中会占用更多资源。

Prototype Bean 应用场景：

适合有状态的 Bean，例如用户会话信息、购物车等，每次请求都需要一个新的实例来维护独立的状态。Prototype Bean 实例创建后，Spring Ioc 不会管理该 Bean 的生命周期，需要开发者自行管理。

Prototype Bean 最佳实践：

- 及时释放资源：由于 Prototype Bean 的生命周期由开发者管理，因此在不需要时要及时释放资源，避免内存泄漏。
- 避免共享状态：Prototype Bean 的每个实例都是独立的，避免在多个实例之间共享状态，以免引发线程安全问题。
- 如果你将 Prototype Bean 注入到 Singleton Bean 中，那么 Singleton Bean 中的 Prototype Bean 实例只会在 Singleton Bean 创建时被注入一次。
