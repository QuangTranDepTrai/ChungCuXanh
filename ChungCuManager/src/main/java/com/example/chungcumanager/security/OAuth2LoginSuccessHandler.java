package com.example.chungcumanager.security;

import com.example.chungcumanager.entity.TaiKhoan;
import com.example.chungcumanager.repository.TaiKhoanRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

/**
 * Xử lý sau khi đăng nhập Google OAuth2 thành công.
 * Nếu email chưa có trong DB → tạo tài khoản RESIDENT mới.
 * Redirect theo role.
 */
@Component
@RequiredArgsConstructor
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final TaiKhoanRepository taiKhoanRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");

        // Tìm hoặc tạo tài khoản theo email
        Optional<TaiKhoan> existing = taiKhoanRepository.findByUsername(email);
        TaiKhoan taiKhoan;
        if (existing.isEmpty()) {
            taiKhoan = new TaiKhoan();
            taiKhoan.setUsername(email);
            taiKhoan.setPassword(null);
            taiKhoan.setRole("RESIDENT");
            taiKhoanRepository.save(taiKhoan);
        } else {
            taiKhoan = existing.get();
        }

        if ("ADMIN".equals(taiKhoan.getRole())) {
            response.sendRedirect("/admin/dashboard");
        } else {
            response.sendRedirect("/resident/home");
        }
    }
}

