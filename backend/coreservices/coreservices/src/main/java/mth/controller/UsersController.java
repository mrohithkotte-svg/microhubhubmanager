package mth.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mth.models.Users;
import mth.service.UsersService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UsersController {

    @Autowired
    UsersService US;

    @PostMapping("/signup")
    public Object Signup(@RequestBody Users U)
    {
        return US.signup(U); 
    }

    @PostMapping("/signin")
    public Object Signin(@RequestBody Map<String, Object> data)
    {
        return US.signin(data);
    }
     @GetMapping("/uinfo")
       public Object uinfo(@RequestHeader("Token") String token)
      {
           return US.uinfo(token);
      }
     @GetMapping("/profile")
       public Object profile(@RequestHeader("Token") String token)
       {
              return US.getProfile(token);       
       }
     @GetMapping("/getallusers/{PAGE}/{SIZE}")
     public Object getAllUsers(@PathVariable("PAGE") int page,@PathVariable("SIZE") int size, @RequestHeader("Token") String token)
     {
        return US.getAllUsers(page, size, token);
     }
    @GetMapping("/test")
    public String test() 
    {
        return "Backend is working"; 
    }
}