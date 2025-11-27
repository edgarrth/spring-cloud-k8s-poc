package com.poc.pocspringcloudk8s;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
@RequestMapping("/usuarios")
public class UserController {

    @Value("${user.default-role}")
    private String defaultRole;

    @Value("${user.welcome-email-enabled}")
    private boolean welcomeEmailEnabled;

    @PostMapping
    public Map<String, Object> registrarUsuario(@RequestBody Map<String, String> payload) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("usuarioRegistrado", payload);
        response.put("rolPorDefecto", defaultRole);
        response.put("envioCorreoBienvenida", welcomeEmailEnabled);
        return response;
    }
}
