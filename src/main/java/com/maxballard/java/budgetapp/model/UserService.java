package com.maxballard.java.budgetapp.model;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.*;
// // import org.springframework.web.servlet.ModelAndView;
// import org.springframework.web.context.request.WebRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.*;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean registerUser(UserDto userDto) {
        if (userRepository.findByUsername(userDto.getUsername()) != null)
            return false; // username already exists

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(
                passwordEncoder.encode(userDto.getPassword()));
        userRepository.save(user);
        return true;
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
