package com.dealership;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;


@SpringBootApplication
@EnableAsync
@OpenAPIDefinition(
        info = @Info(
                title = "Dealer & Vehicle Management System API",
                version = "1.0.0",
                description = "This project provides a complete REST API solution for managing Dealers, Vehicles, and Payments within a dealership platform. "
                        + "It includes features like dealer registration, vehicle inventory management, payment processing, and fetching premium dealer vehicles.",
                contact = @Contact(
                        name = "Sahil Ansari",
                        email = "mrsahil2341@gmail.com",
                        url = "https://github.com/sahil"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        servers = {
                @Server(url = "http://localhost:9898", description = "Local Development Server")
        }
)
public class DealerAndVehicleManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(DealerAndVehicleManagementApplication.class, args);
    }
}
