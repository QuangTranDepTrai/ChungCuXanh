package com.example.chungcumanager.controller.admin;

import com.example.chungcumanager.entity.CanHo;
import com.example.chungcumanager.service.CanHoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/canho")
@RequiredArgsConstructor
public class CanHoController {

    private final CanHoService canHoService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("canHoList", canHoService.findAll());
        return "admin/canho/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("canHo", new CanHo());
        return "admin/canho/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute CanHo canHo, BindingResult result,
                         RedirectAttributes ra) {
        if (result.hasErrors()) return "admin/canho/create";
        if (canHoService.existsByMaCanHo(canHo.getMaCanHo())) {
            result.rejectValue("maCanHo", "duplicate", "Mã căn hộ đã tồn tại");
            return "admin/canho/create";
        }
        canHoService.save(canHo);
        ra.addFlashAttribute("success", "Thêm căn hộ thành công!");
        return "redirect:/admin/canho";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("canHo", canHoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy căn hộ")));
        return "admin/canho/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, @Valid @ModelAttribute CanHo canHo,
                       BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) return "admin/canho/edit";
        canHo.setId(id);
        canHoService.save(canHo);
        ra.addFlashAttribute("success", "Cập nhật thành công!");
        return "redirect:/admin/canho";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        canHoService.deleteById(id);
        ra.addFlashAttribute("success", "Xóa thành công!");
        return "redirect:/admin/canho";
    }
}

