package com.example.chungcumanager.security;

import com.example.chungcumanager.entity.TaiKhoan;
import com.example.chungcumanager.repository.TaiKhoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final TaiKhoanRepository taiKhoanRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        TaiKhoan tk = taiKhoanRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy tài khoản: " + username));

        return new User(
                tk.getUsername(),
                tk.getPassword() != null ? tk.getPassword() : "",
                List.of(new SimpleGrantedAuthority("ROLE_" + tk.getRole()))
        );
    }
}
