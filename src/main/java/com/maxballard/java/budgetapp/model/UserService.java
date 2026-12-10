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
    // @Autowired // @Autowired
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean registerUser(UserDto userDto) {
        if (userRepository.existsByUsername(userDto.getUsername()))
            return false;

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(
            passwordEncoder.encode(userDto.getPassword()));
        userRepository.save(user);
        return true;
    }
}
