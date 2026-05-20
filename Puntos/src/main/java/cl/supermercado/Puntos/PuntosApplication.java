package cl.supermercado.Puntos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class PuntosApplication {

	public static void main(String[] args) {
		SpringApplication.run(PuntosApplication.class, args);
	}

}
