package com.example.chungcumanager.controller.admin;

import com.example.chungcumanager.entity.ThongBao;
import com.example.chungcumanager.service.ThongBaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/thongbao")
@RequiredArgsConstructor
public class ThongBaoController {

    private final ThongBaoService thongBaoService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("thongBaoList", thongBaoService.findAll());
        return "admin/thongbao/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        ThongBao tb = new ThongBao();
        tb.setNgayDang(LocalDate.now());
        tb.setNguoiDang("Ban Quản Lý");
        model.addAttribute("thongBao", tb);
        return "admin/thongbao/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute ThongBao thongBao, BindingResult result,
                         Authentication auth, RedirectAttributes ra) {
        if (result.hasErrors()) return "admin/thongbao/create";
        if (thongBao.getNgayDang() == null) thongBao.setNgayDang(LocalDate.now());
        thongBaoService.save(thongBao);
        ra.addFlashAttribute("success", "Thêm thông báo thành công!");
        return "redirect:/admin/thongbao";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("thongBao", thongBaoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thông báo")));
        return "admin/thongbao/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, @Valid @ModelAttribute ThongBao thongBao,
                       BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) return "admin/thongbao/edit";
        thongBao.setId(id);
        thongBaoService.save(thongBao);
        ra.addFlashAttribute("success", "Cập nhật thành công!");
        return "redirect:/admin/thongbao";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        thongBaoService.deleteById(id);
        ra.addFlashAttribute("success", "Xóa thành công!");
        return "redirect:/admin/thongbao";
    }
}

