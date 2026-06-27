package com.krakedev.jwt.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.krakedev.jwt.entidades.Usuario;
import com.krakedev.jwt.services.UsuarioService;
import com.krakedev.jwt.utils.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario){

        return ResponseEntity.ok(service.registrar(usuario));

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario usuario){

        Usuario usuarioLogueado =
                service.login(
                        usuario.getUsername(),
                        usuario.getPassword());

        if(usuarioLogueado != null){

            String token = JwtUtil.generarToken(
                    usuarioLogueado.getUsername(),
                    usuarioLogueado.getRol());

            Map<String,String> respuesta = new HashMap<>();

            respuesta.put("token", token);

            return ResponseEntity.ok(respuesta);

        }

        return ResponseEntity.status(401)
                .body("Credenciales incorrectas");

    }
    
    @GetMapping("/perfil")
    public ResponseEntity<?> perfil(
            @RequestHeader("Authorization") String authorization){

        try{

            if(authorization == null ||
                    !authorization.startsWith("Bearer ")){

                return ResponseEntity.status(401)
                        .body("Token no proporcionado");

            }

            String token = authorization.substring(7);

            DecodedJWT jwt = JwtUtil.validarToken(token);

            String username = JwtUtil.obtenerUsername(jwt);

            String rol = JwtUtil.obtenerRol(jwt);

            return ResponseEntity.ok(
                    "Bienvenido " + username + ". Tu rol es: " + rol);

        }catch(Exception e){

            return ResponseEntity.status(401)
                    .body("Token inválido o expirado");

        }

    }

}