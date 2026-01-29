package amazon_lite.com.service;


import amazon_lite.com.dto.AuthRequest;
import amazon_lite.com.dto.SignupRequest;
import amazon_lite.com.model.User;
import amazon_lite.com.repository.UserRepository;
import amazon_lite.com.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String signup(SignupRequest request) {

        if(userRepository.findByUsername(request.getUsername()).isPresent()){
            throw new RuntimeException("Username already exists!");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);

        return "user registered successfully!";
    }


    public String login(AuthRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(()-> new RuntimeException("Username not found!"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Passwords don't match!");
        }

        return jwtUtil.generateToken(user.getUsername(), user.getRole());

    }


}
