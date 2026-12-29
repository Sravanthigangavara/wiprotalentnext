package app;

import java.util.*;
import org.springframework.cloud.openfeign.*;
import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableFeignClients

public class App {
    public static void main(String[] a) {
        SpringApplication.run(App.class, a);
    }
}
