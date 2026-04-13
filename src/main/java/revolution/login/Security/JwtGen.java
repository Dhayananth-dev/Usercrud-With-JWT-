package revolution.login.Security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtGen {
    
    private final String secret="asdfghjklmnbvcxdftyujnbvfgyuiojhbnjuygvbnbgfg";
    private final long time=1000* 60 * 60;
    private final Key key=Keys.hmacShaKeyFor(secret.getBytes());

    public String generateToken(String email){
          
        return Jwts.builder().setSubject(email)
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(new Date(System.currentTimeMillis()+time))
        .signWith(key,SignatureAlgorithm.HS256).compact();
    }
    public boolean validate(String token,String email){
          final String extractedUsername=extractUsername(token);
          return extractedUsername.equals(email) && !isTokenExpired(token);
    }
    public String extractUsername(String token){
        return exrtractClaim(token).getSubject();
    }
    private Claims exrtractClaim(String token){
      return  Jwts.parser().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }
    private boolean isTokenExpired(String token){
            return exrtractClaim(token).getExpiration().before(new Date());
    }
}
