package com.maxballard.java.budgetapp.model;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.*;
// // import org.springframework.web.servlet.ModelAndView;
// import org.springframework.web.context.request.WebRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.*;
import com.maxballard.java.budgetapp.dto.*;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository; // {{{
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    } // }}}

    public boolean        existsByUsername(String username) { return this.userRepository.existsByUsername(username); }
    public Optional<User> findByUsername(String username)   { return this.userRepository.findByUsername(username); }
    public boolean        registerUser(NewUserDto newUserDto) {
        if (userRepository.existsByUsername(newUserDto.username()))
            return false;

        User user = new User();
        user.setUsername(newUserDto.username());
        user.setPassword(
            passwordEncoder.encode(newUserDto.password()));
        userRepository.save(user);
        return true;
    }


    public void save(User user) { this.userRepository.save(user); }

    // public UserProfileDto getProfile(Long id) {
    //
    // }
}
