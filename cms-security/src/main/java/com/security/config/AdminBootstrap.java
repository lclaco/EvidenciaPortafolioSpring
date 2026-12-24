package com.security.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.security.model.Usuario;
import com.security.service.UsuarioService;

@Configuration
public class AdminBootstrap {
    @Bean
    CommandLineRunner bootstrapAdmin(UsuarioService usuarios) {
        return args -> {
            String email = System.getenv("APP_ADMIN_EMAIL");
            String password = System.getenv("APP_ADMIN_PASSWORD");
            if (usuarios.cantidadUsuarios() == 0
                    && email != null && !email.isBlank()
                    && password != null && password.length() >= 12) {
                usuarios.crearUsuario(new Usuario(null, email, password, "ADMIN"));
            }
        };
    }
}
