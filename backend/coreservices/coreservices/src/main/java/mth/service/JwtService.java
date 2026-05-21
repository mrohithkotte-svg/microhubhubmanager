package mth.service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims; //for claims
import io.jsonwebtoken.Jwts; // for jwts 
import io.jsonwebtoken.security.Keys; // for key
 
@Service
public class JwtService 
{
   public final String SECRET_KEY = "qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM0987654321";//user defined
   
   public final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
   
   public String generateJWT(String username, int role) throws Exception
   {
      Map<String, Object> payload = new HashMap<>();
      payload.put("username", username);
      payload.put("role", role); 
      
      return Jwts.builder() //pre-defined function
          .claims(payload) // secret_key 
          .issuedAt(new Date()) // activation from the perticular day
          .expiration(new Date(new Date().getTime() + 86400000)) // time in secs is user defined , it remains active for a day and later it gets exparied
          .signWith(key)    // token of secrect_key
          .compact(); // compacts into the jwt's format
    }                                                         
    public Map<String, Object> validateJWT(String token)throws Exception //each token must be matched to the perticular user 
    {
      Claims claims = Jwts.parser() 
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
      
      Date expiration = claims.getExpiration();
      Map<String, Object> payload  = new HashMap<>();
      
      if(expiration == null || expiration.before(new Date()))
        throw new Exception("Invalid Token!");
      
      payload.put("username", claims.get("username"));
      payload.put("role", claims.get("role"));
      
      return payload;
    }
}