package com.example.chungcumanager.controller.resident;

import com.example.chungcumanager.entity.*;
import com.example.chungcumanager.repository.TaiKhoanRepository;
import com.example.chungcumanager.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/resident")
@RequiredArgsConstructor
public class ResidentController {

    private final TaiKhoanRepository taiKhoanRepository;
    private final HoaDonService hoaDonService;
    private final PhanAnhService phanAnhService;
    private final ThongBaoService thongBaoService;
    private final FileUploadService fileUploadService;

    /** Lấy username từ cả form login và OAuth2 login */
    private String getUsername(Authentication auth) {
        if (auth.getPrincipal() instanceof OAuth2User) {
            OAuth2User oAuth2User = (OAuth2User) auth.getPrincipal();
            return oAuth2User.getAttribute("email");
        }
        return auth.getName();
    }

    /** Lấy căn hộ của tài khoản đang đăng nhập */
    private CanHo getCanHo(Authentication auth) {
        String username = getUsername(auth);
        return taiKhoanRepository.findByUsername(username)
                .map(TaiKhoan::getCanHo)
                .orElse(null);
    }

    @GetMapping("/home")
    public String home(Authentication auth, Model model) {
        model.addAttribute("canHo", getCanHo(auth));
        return "resident/home";
    }

    @GetMapping("/hoadon")
    public String hoadon(Authentication auth, Model model) {
        CanHo canHo = getCanHo(auth);
        model.addAttribute("canHo", canHo);
        if (canHo != null) {
            model.addAttribute("hoaDonList", hoaDonService.findByCanHoId(canHo.getId()));
        }
        return "resident/hoadon";
    }

    @GetMapping("/phananh")
    public String phananhList(Authentication auth, Model model) {
        CanHo canHo = getCanHo(auth);
        model.addAttribute("canHo", canHo);
        model.addAttribute("phanAnh", new PhanAnh());
        if (canHo != null) {
            model.addAttribute("phanAnhList", phanAnhService.findByCanHoId(canHo.getId()));
        }
        return "resident/phananh";
    }

    @PostMapping("/phananh/gui")
    public String guiPhanAnh(Authentication auth,
                              @Valid @ModelAttribute PhanAnh phanAnh,
                              BindingResult result,
                              @RequestParam(value = "file", required = false) MultipartFile file,
                              RedirectAttributes ra) {
        if (result.hasErrors()) return "redirect:/resident/phananh";

        CanHo canHo = getCanHo(auth);
        phanAnh.setCanHo(canHo);
        phanAnh.setNgayGui(LocalDate.now());
        phanAnh.setTrangThaiXuLy("Chưa xử lý");

        // Upload ảnh nếu có
        if (file != null && !file.isEmpty()) {
            try {
                String path = fileUploadService.saveFile(file);
                phanAnh.setHinhAnh(path);
            } catch (Exception e) {
                ra.addFlashAttribute("error", "Lỗi upload ảnh: " + e.getMessage());
                return "redirect:/resident/phananh";
            }
        }

        phanAnhService.save(phanAnh);
        ra.addFlashAttribute("success", "Gửi phản ánh thành công!");
        return "redirect:/resident/phananh";
    }

    @GetMapping("/thongbao")
    public String thongbao(Model model) {
        model.addAttribute("thongBaoList", thongBaoService.findAll());
        return "resident/thongbao";
    }
}

