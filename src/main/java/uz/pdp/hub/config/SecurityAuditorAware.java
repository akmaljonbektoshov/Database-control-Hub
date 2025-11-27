package uz.pdp.hub.config;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class SecurityAuditorAware implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        // 1. Spring Security ishlatayotgan bo‘lsangiz (eng ko‘p shu)
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal().equals("anonymousUser")) {
//            return Optional.empty();
//        }
//        return Optional.of(auth.getName()); // masalan: "john.doe@gmail.com" yoki "user123"

        // todo ---------- buni olib tashlash kerak
        return Optional.ofNullable("");

        // 2. Agar JWT token ishlatayotgan bo‘lsangiz
        // return Optional.of(JwtUtils.getCurrentUsername());

        // 3. Agar oddiy login bo‘lsa
        // return Optional.ofNullable(CurrentUserHolder.getCurrentUsername());
    }
}
