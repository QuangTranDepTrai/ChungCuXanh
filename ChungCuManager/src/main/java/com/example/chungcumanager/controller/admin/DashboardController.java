package com.example.chungcumanager.controller.admin;

import com.example.chungcumanager.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class DashboardController {

    private final CanHoService canHoService;
    private final CuDanService cuDanService;
    private final HoaDonService hoaDonService;
    private final PhanAnhService phanAnhService;

    @GetMapping({"/dashboard", ""})
    public String dashboard(Model model) {
        model.addAttribute("tongCanHo", canHoService.findAll().size());
        model.addAttribute("tongCuDan", cuDanService.findAll().size());
        model.addAttribute("tongHoaDonChuaDong", hoaDonService.countChuaDong());
        model.addAttribute("tongPhanAnhChuaXuLy", phanAnhService.countChuaXuLy());
        return "admin/dashboard";
    }
}
