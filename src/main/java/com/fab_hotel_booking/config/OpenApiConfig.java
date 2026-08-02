package com.fab_hotel_booking.config;



import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Fab Hotel Booking API",
                version = "4.1",
                description = "REST API for Fab Hotel Booking application"
        )
)
public class OpenApiConfig {

}
