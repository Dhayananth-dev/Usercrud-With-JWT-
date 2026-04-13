package revolution.login.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import revolution.login.dao.Users;
import revolution.login.dto.UserLogin;
import revolution.login.dto.UserRegister;
import revolution.login.service.UserService;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@AllArgsConstructor
public class Logincontroller {
    private final UserService service;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Users> createUser(@Valid @RequestBody UserRegister register) {

        return service.createUser(register);
    }
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public Map<String,Object> postMethodName(@RequestBody UserLogin login) {
        return service.signIn(login);
    }
    @GetMapping("/view")
    @ResponseStatus(HttpStatus.OK)
    public Map<String,List<Users>> fetch() {
        return service.fetch();
    }
    
    
 
    }
