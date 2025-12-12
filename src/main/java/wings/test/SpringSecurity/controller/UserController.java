package wings.test.SpringSecurity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import wings.test.SpringSecurity.dto.UserDto;
import wings.test.SpringSecurity.model.User;
import wings.test.SpringSecurity.service.UserService;
    
@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public User signup(@RequestBody UserDto userDto){
        return userService.CreateNewUser(userDto);
    }


    @PostMapping("/signin")
    public String signin(@RequestBody UserDto userDto){
        return userService.VerifyUser(userDto);
    }

    @GetMapping("/")
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<User> listUsers(){
        return userService.ListUsers();
    }
}
