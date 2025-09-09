package org.example.jiraproject.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.example.jiraproject.model.UsersOr;
import org.example.jiraproject.repository.UserRepository;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.management.relation.Role;
import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter { // Spring securtiyde bu xusui filter class-dir
    // bu Filter her defe Http request gelende yalniz 1 defe ise dusur

    private final JwtUtill jwtUtill; // tokeni parse etmek ucun yeni acmaq ucun util
    private final UserRepository userRepository; // Username ile useri DB -dan tapmag ucun

    @Override   // bu metod her request gelende isleyecek ve cavab alacaq ,cavabi diger filterlere oturecek
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String autHeader = request.getHeader("Authorization");  // requestin Header-inda Authorization varmi ona baxiriq:
        if (autHeader == null || !autHeader.startsWith("Bearer ")) { // eger Header yoxdur ve ya basligda Bearer yazilmirsa demek token yoxdur
            filterChain.doFilter(request, response); // bele halda artiq hecne etmirik requesti otururuk
            return;
        }

        String token = autHeader.substring(7);

        String username = jwtUtill.extractUsername(token); // tokeni aciriq icinden username cixardiriq
        UsersOr user = userRepository.findByUsername(username).orElse(null); // DB-dan hemin username axtaririq yoxdusa null verecek
        if (user != null) {  // eger user DB-da varsa o useri login olunmus kimi qeyd edirik
            UsernamePasswordAuthenticationToken authentication =  // Spring securityde useri temsil eden Objectdir
                    new UsernamePasswordAuthenticationToken
                            (user.getUsername(),  // userin username-i cixardilir(princpial) login olub olmadigi baxilir
                                    null, // sifre lazm deyil
                                    List.of()); // rol ve icazeler teyin edilir (bos)
            SecurityContextHolder.getContext().setAuthentication(authentication); // Spring security artiq bilirki  user artiq login olub ve token dogrudur:
        }
        filterChain.doFilter(request, response);
        //sonda filter diger hisselere oturulur ve controller isleyir
        //requesti diger merheleye otur

    }


}
