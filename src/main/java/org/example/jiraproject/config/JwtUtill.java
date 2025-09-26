package org.example.jiraproject.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.sql.Date;

@Component  // bu anotasiya hazir obyekt yaradir

public class JwtUtill {

    private final String SECRET = "mySecretKeyThatIsAtLeast256BitsLongAndSecure123";   // tokeni imzalamaq ucun gizli acardir (256) bit olmalidir
    private final long EXPIRATIOn = 3600000;  // 1 saat


    public String generateToken(String username) {
        return Jwts.builder() // yeni token yaratmaga baslayir
                .setSubject(username) // userin adi username icerisinde username saxlayir (tokenin)
                .setIssuedAt(new Date(System.currentTimeMillis())) // tokenin yaradilma vaxdi
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATIOn)) // tokenin bitme vaxti
                .signWith(SignatureAlgorithm.HS256, SECRET)   // Tokeni HS 256 algoritmi ile imzalayir (gizli acar Secret)
                .compact();  //  Tokeni String formatina cevirir (hazir token)
    }

    public String extractUsername(String token) {
        return Jwts.parser() // yeni parser yaradir (tokeni yoxlamaq ucun)
                .setSigningKey(SECRET.getBytes())  // tokeni imzalayan acari verir ki imzani yoxlaya bilsin
                .build()     // parseri hazir edir
                .parseClaimsJws(token)  // tokeni parser edir eger token saxtadirsa burada exception atir
                .getBody()  // tokenin icindeki melumatlari qaytarir
                .getSubject(); // oradan username cixardir
    }
}
