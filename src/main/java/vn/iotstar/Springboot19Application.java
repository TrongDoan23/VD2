package vn.iotstar;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import vn.iotstar.entity.*;
import vn.iotstar.repository.*;

@SpringBootApplication
public class Springboot19Application {
    public static void main(String[] args) {
        SpringApplication.run(Springboot19Application.class, args);
    }

    @Bean
    CommandLineRunner init(RoleRepository roles, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            Role role = roles.findByName("ROLE_USER")
                    .orElseGet(() -> roles.save(Role.builder().name("ROLE_USER").build()));
            if (users.findByUsername("user01").isEmpty()) {
                users.save(User.builder().username("user01").email("user01@gmail.com")
                        .password(encoder.encode("123456")).fullName("Nguyễn Hữu Trung")
                        .images("/images/user.png").role(role).build());
            }
        };
    }
}
