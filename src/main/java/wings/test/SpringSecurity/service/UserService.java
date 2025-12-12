package wings.test.SpringSecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import wings.test.SpringSecurity.dto.UserDto;
import wings.test.SpringSecurity.model.User;
import wings.test.SpringSecurity.repository.UserRepository;

@Service
public class UserService {
 
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    public User CreateNewUser(UserDto userDto){
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));

        user.setRoles("USER");
        return userRepository.save(user);
    } 

    public String VerifyUser(UserDto userDto){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userDto.getUsername(), userDto.getPassword()));
        if (!authentication.isAuthenticated()) {
            return "Invalid Credentials";
        }
        return jwtService.generateJwtToken(userDto.getUsername());
    }

    public List<User> ListUsers(){
        return userRepository.findAll();
    }
    
}
