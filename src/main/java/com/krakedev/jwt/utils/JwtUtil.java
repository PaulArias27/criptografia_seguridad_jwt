package com.krakedev.jwt.utils;

import java.util.Date;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

public class JwtUtil {

    private static final String SECRET = "mi_clave_super_secreta";

    public static String generarToken(String username, String rol) {

        Algorithm algoritmo = Algorithm.HMAC256(SECRET);

        return JWT.create()
                .withSubject(username)
                .withClaim("rol", rol)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + 30 * 60 * 1000))
                .sign(algoritmo);

    }
    
    public static DecodedJWT validarToken(String token) {

        Algorithm algoritmo = Algorithm.HMAC256(SECRET);

        JWTVerifier verifier = JWT.require(algoritmo).build();

        return verifier.verify(token);

    }
    
    public static String obtenerUsername(DecodedJWT jwt){

        return jwt.getSubject();

    }
    
    public static String obtenerRol(DecodedJWT jwt){

        return jwt.getClaim("rol").asString();

    }

}
