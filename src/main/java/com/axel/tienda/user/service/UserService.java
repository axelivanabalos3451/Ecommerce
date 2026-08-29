package com.axel.tienda.user.service;



import com.axel.tienda.security.JwtService;
import com.axel.tienda.user.dto.UserLoginRequest;
import com.axel.tienda.user.dto.UserResponse;
import com.axel.tienda.user.entity.User;
import com.axel.tienda.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.axel.tienda.user.dto.UserRegisterRequest;

import java.util.Optional;


@Service
public class UserService {

    //una vez que UserService recibe su Repository mediante el constructor, no queremos que cambie durante la vida del objeto por eso el final
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService JwtService;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService)
    {
        this.userRepository=userRepository;
        this.passwordEncoder = passwordEncoder;
        JwtService = jwtService;
    }




    public UserResponse register(UserRegisterRequest request) {

        Optional<User>existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("El email ya está registrado");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setUserName(request.getUsername());
        String passwordHash= passwordEncoder.encode(request.getPassword());
        user.setPassword(passwordHash);

        User savedUser = userRepository.save(user);

        UserResponse userResponse =new UserResponse();
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setUserName(savedUser.getUserName());
        userResponse.setId(savedUser.getId());

        return userResponse;
    }

    public UserResponse login(UserLoginRequest request)
    {
        Optional<User>existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isEmpty())
        {
            throw new RuntimeException("mail o contraseña incorrecto");
        }

        User user =existingUser.get();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword()))
        {
            throw new RuntimeException("mail o contraseña incorrecto");

        }

        String token = JwtService.generateToken(user.getEmail());
        UserResponse userResponse= new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setUserName(user.getUserName());
        userResponse.setEmail(user.getEmail());
        userResponse.setToken(token);


        return userResponse;
    }


}
