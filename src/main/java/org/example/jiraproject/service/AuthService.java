package org.example.jiraproject.service;

import lombok.RequiredArgsConstructor;
import org.example.jiraproject.config.JwtUtill;
import org.example.jiraproject.jpa.UsersOr;
import org.example.jiraproject.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;  // DB ile islemek ucun obyektini yaradiriq elaqelendirmek ucun. Userleri tapir ve saxlayir:
    private final PasswordEncoder passwordEncoder;  // Shifreleri hashlemek ucun ve yoxlamaq ucun encoder yaziriq
    private final JwtUtill jwtUtill; // Jwt token yaratmaq ucun servis
    private final AuthenticationManager authenticationManager;

    public String signUp(String username, String password) {  // yeni user qeydiyyati ucun metod yaziriq
        if (userRepository.findByUsername(username).isPresent()) { // eger DB-da bu eyni  username artiq varsa
            throw new RuntimeException("User already exists"); // exception atiriq ve icaze vermirik
        }

        UsersOr user = new UsersOr(); // yeni User obyekti yaradiriq
        user.setUsername(username);  // usernamei qoyuruq
        user.setPassword(passwordEncoder.encode(password));  // sifreni Bcrypt ile hashlayiriq
        user.setRole("USER");  // User rolu veririk
        userRepository.save(user);  // Db-ya save edirik
        return "User registered successfully"; // User artiq qeydiyatdin ugurla kecib
    }
    public String signIn(String username, String password) {
        // AuthenticationManager istifadə olunur
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

//    public String signIn(String username, String password) {  // daxil olma metodu yaradiriq
//        UsersOr user = userRepository.findByUsername(username)  // username ile user tapirig
//                .orElseThrow(() -> new RuntimeException("User not found")); // eger yoxdusa bele bir user xeta atiriq
//        if (!passwordEncoder.matches(password, user.getPassword())) {  //daxil edilen sifre DB-da uygun gelmirse
//            throw new RuntimeException("Invalid password");  // xeta atiriq : Sifre yalnisdir
//        }
        return jwtUtill.generateToken(username);  // // eger hersey duzgundurse Token yaradiriq ve qaytaririq
    }


}
