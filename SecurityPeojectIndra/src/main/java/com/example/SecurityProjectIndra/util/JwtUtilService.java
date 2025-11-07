package com.example.SecurityProjectIndra.util;

import com.example.SecurityProjectIndra.repository.RoleRepository;
import com.example.SecurityProjectIndra.repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.websocket.Decoder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;


@Component
public class JwtUtilService {


    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Value("${jwt.secret-key}")
    private String secreteKey;

    public JwtUtilService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public Claims extractAllClaims(String token){

      return Jwts.parserBuilder()
              .setSigningKey(getSignInKey()).
              build().
              parseClaimsJws(token).getBody();
  }

  public String extractName(String token){

      return extractClaims(token,Claims::getSubject);

  }

  public <T> T extractClaims(String token, Function<Claims,T> claimsResolver){

       Claims claims=extractAllClaims(token);

       return claimsResolver.apply(claims);

  }

  public String generateToken(UserDetails userDetails){

      HashMap<String,Object> claims=new HashMap<>();

      Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

      claims.put("TokenType","Active");
      claims.put("Roles",authorities);

      return  Jwts.builder().

              setClaims(claims).
              setSubject(userDetails.getUsername()).
              signWith(getSignInKey(), SignatureAlgorithm.HS256).
              setIssuedAt(new Date()).
              setExpiration(Date.from(Instant.now().plus(10,ChronoUnit.MINUTES)))
              .compact();

  }

  public String generateRefreshToken(UserDetails userDetails){

      Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

      System.out.println("Username ----->"+userDetails.getUsername());
      HashMap<String,Object> claims=new HashMap<>();
      claims.put("TokenType","refreshedToken");
      claims.put("Roles",authorities);


      return Jwts.builder().
              setClaims(claims).
              setSubject(userDetails.getUsername()).
              signWith(getSignInKey(),SignatureAlgorithm.HS256)
              .setIssuedAt(new Date()).
              setExpiration(Date.from(Instant.now().plus(10,ChronoUnit.DAYS))).
              compact();
  }

  public  Date extractExpirationTime(String token){
      return extractClaims(token,Claims::getExpiration);
  }

  public boolean isTokenExpired(String token){

      return extractExpirationTime(token).before(new Date());

  }

  public String tokenType(String token){

        return extractClaims(token,claims -> claims.get("TokenType",String.class));
  }

  public Key getSignInKey(){

      byte[] keyBytes= Decoders.BASE64.decode(secreteKey);

      return Keys.hmacShaKeyFor(keyBytes);
  }

}
