package mth.service;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import mth.models.Users;
import mth.repository.UsersRepository;

@Service
public class UsersService {

    @Autowired 
    UsersRepository UR;

    @Autowired 
    JwtService Jwt;

    public Object signup(Users U)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            Object id = UR.checkByEmail(U.getEmail());

            if(id != null)
            {
                response.put("code", 501);
                response.put("message", "Email ID already registered");
            }
            else
            {
                U.setRole(1);
                U.setStatus(1);

                UR.save(U);

                response.put("code", 200);
                response.put("message", "User account has been created.");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    public Object signin(Map<String, Object> data)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            Object role = UR.validateCredentials(
                data.get("username").toString(),
                data.get("password").toString()
            );

            if(role != null)
            {
                String username = data.get("username").toString();

                int r = Integer.parseInt(role.toString());

                response.put("code", 200);

                response.put("jwt", Jwt.generateJWT(username, r));
            }
            else
            {
                response.put("code", 404);
                response.put("message", "Invalid credentials");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    public Object uinfo(String token)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            Map<String, Object> payload = Jwt.validateJWT(token);

            String email = (String) payload.get("username");

            Users U = UR.findByEmail(email);

            List<Object> menuList = UR.getMenus(Long.valueOf(U.getRole()));

            response.put("code", 200);
            response.put("fullname", U.getFullname());
            response.put("menulist", menuList);
            response.put("email", U.getEmail());
            response.put("phone", U.getPhone());
            response.put("role", U.getRole());
        }
        catch(Exception e)
        {
            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }
    public Object getProfile(String token)
    {
        Map<String, Object> response = new HashMap<>();
 
        try
        {
            Map<String, Object> payload = Jwt.validateJWT(token);

            String email = (String) payload.get("username");

            List<Object[]> user = UR.profileByEmail(email);

            response.put("code", 200);
            response.put("user", user.get(0));
        }
        catch(Exception e)
        {
            e.printStackTrace();

            response.put("code", 500);
            response.put("message", e.getMessage());
        }
        return response;
    }
    public Object getAllUsers(int page , int size , String token)
    {
       Map<String, Object> response = new HashMap<>();
       try
       {
         Jwt.validateJWT(token);
         Pageable pageable = PageRequest.of(page-1,size);
         Page<Users> users = UR.findAll(pageable);
         response.put("code", 200);
         response.put("page", page);
         response.put("size", size);
         response.put("total", users.getTotalPages());
         response.put("users", users.getContent());
       } 
       catch(Exception e)
         {
             e.printStackTrace();

             response.put("code", 500);
             response.put("message", e.getMessage());
         }

         return response;
    }
}