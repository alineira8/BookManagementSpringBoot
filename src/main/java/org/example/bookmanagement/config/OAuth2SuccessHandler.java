package org.example.bookmanagement.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.example.bookmanagement.Entity.User;
import org.example.bookmanagement.Repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class

OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        // Google uses "email", GitHub uses "login"
        String username = oAuth2User.getAttribute("email");
        if (username == null) {
            username = oAuth2User.getAttribute("login");
        }

        // Auto-register if first time
        String finalUsername = username;
        userRepository.findByUsername(username).orElseGet(() -> {
            User newUser = new User();
            newUser.setUsername(finalUsername);
            newUser.setPassword(""); // no password for OAuth users
            newUser.setRole("USER");
            return userRepository.save(newUser);
        });

        String token = jwtUtil.generateToken(username);

        // Redirect to /swagger-ui.html with token as query param so user can copy it
        response.sendRedirect("/swagger-ui.html?token=" + token);
    }
}
