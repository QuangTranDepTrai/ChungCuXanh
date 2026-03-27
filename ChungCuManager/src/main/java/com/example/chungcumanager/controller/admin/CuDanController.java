package com.example.chungcumanager.controller.admin;

import com.example.chungcumanager.entity.CuDan;
import com.example.chungcumanager.service.CanHoService;
import com.example.chungcumanager.service.CuDanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/cudan")
@RequiredArgsConstructor
public class CuDanController {

    private final CuDanService cuDanService;
    private final CanHoService canHoService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("cuDanList", cuDanService.findAll());
        return "admin/cudan/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("cuDan", new CuDan());
        model.addAttribute("canHoList", canHoService.findAll());
        return "admin/cudan/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute CuDan cuDan, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("canHoList", canHoService.findAll());
            return "admin/cudan/create";
        }
        cuDanService.save(cuDan);
        ra.addFlashAttribute("success", "Thêm cư dân thành công!");
        return "redirect:/admin/cudan";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("cuDan", cuDanService.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy cư dân")));
        model.addAttribute("canHoList", canHoService.findAll());
        return "admin/cudan/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, @Valid @ModelAttribute CuDan cuDan,
                       BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("canHoList", canHoService.findAll());
            return "admin/cudan/edit";
        }
        cuDan.setId(id);
        cuDanService.save(cuDan);
        ra.addFlashAttribute("success", "Cập nhật thành công!");
        return "redirect:/admin/cudan";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        cuDanService.deleteById(id);
        ra.addFlashAttribute("success", "Xóa thành công!");
        return "redirect:/admin/cudan";
    }
}

