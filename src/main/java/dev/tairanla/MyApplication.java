package dev.tairanla;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Spring MVC 构造型注解
@SpringBootApplication // SpringBootApplication 结合了 SpringBootConfiguration,
// EnableAutoConfiguration, ComponentScan
public class MyApplication {

	private static final Logger log = LoggerFactory.getLogger(MyApplication.class);

	@RequestMapping("/") // Spring MVC 请求映射注解
	String home() {
		log.info("=== Info log ===");
		log.warn("=== Warn log ===");
		log.error("=== Error log ===");

		return "Hello World!";
	}

	public static void main(String[] args) {
		SpringApplication.run(MyApplication.class, args);
	}

}