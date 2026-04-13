package revolution.login.service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import revolution.login.Security.JwtGen;
import revolution.login.dao.Users;
import revolution.login.dto.UserLogin;
import revolution.login.dto.UserRegister;
import revolution.login.repository.UserRepo;

@Service
@AllArgsConstructor
public class UserService {
  private final PasswordEncoder encoder;
  private final UserRepo repo;
  private final JwtGen jwtGen; 

  public Map<String, Users> createUser(UserRegister register) {
    Users reg = new Users(null, register.getName(), register.getEmail(), encoder.encode(register.getPassword()),
        Date.valueOf(LocalDate.now()));
    Users us = repo.save(reg);
    return Map.of("Registerd", us);
  }
  public Map<String, Object> signIn(UserLogin login) {
    Optional<Users> user = repo.findByEmail(login.getEmail());
    if (user.isPresent() && encoder.matches(login.getPassword(),user.get().getPassword())) {
      String jwt=jwtGen.generateToken(user.get().getEmail());
      return Map.of("msg","Login Success","token",jwt);
    }else{
      return Map.of("Error","Invalid Token");
    }
   
  }
  public Map<String,List<Users>> fetch() {
    List<Users> user=repo.findAll();
    return Map.of("Data",user);
  }
}
