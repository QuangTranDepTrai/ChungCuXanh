package com.example.chungcumanager.controller.admin;

import com.example.chungcumanager.entity.HoaDon;
import com.example.chungcumanager.service.CanHoService;
import com.example.chungcumanager.service.HoaDonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/hoadon")
@RequiredArgsConstructor
public class HoaDonController {

    private final HoaDonService hoaDonService;
    private final CanHoService canHoService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("hoaDonList", hoaDonService.findAll());
        return "admin/hoadon/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        HoaDon hd = new HoaDon();
        hd.setNgayTao(LocalDate.now());
        model.addAttribute("hoaDon", hd);
        model.addAttribute("canHoList", canHoService.findAll());
        return "admin/hoadon/create";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute HoaDon hoaDon, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("canHoList", canHoService.findAll());
            return "admin/hoadon/create";
        }
        if (hoaDon.getCanHo() != null && hoaDonService.existsByCanHoIdAndThangAndNam(
                hoaDon.getCanHo().getId(), hoaDon.getThang(), hoaDon.getNam())) {
            result.rejectValue("thang", "duplicate",
                    "Căn hộ này đã có hóa đơn tháng " + hoaDon.getThang() + "/" + hoaDon.getNam());
            model.addAttribute("canHoList", canHoService.findAll());
            return "admin/hoadon/create";
        }
        if (hoaDon.getNgayTao() == null) hoaDon.setNgayTao(LocalDate.now());
        hoaDonService.save(hoaDon);
        ra.addFlashAttribute("success", "Thêm hóa đơn thành công!");
        return "redirect:/admin/hoadon";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("hoaDon", hoaDonService.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn")));
        model.addAttribute("canHoList", canHoService.findAll());
        return "admin/hoadon/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, @Valid @ModelAttribute HoaDon hoaDon,
                       BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("canHoList", canHoService.findAll());
            return "admin/hoadon/edit";
        }
        hoaDon.setId(id);
        hoaDonService.save(hoaDon);
        ra.addFlashAttribute("success", "Cập nhật thành công!");
        return "redirect:/admin/hoadon";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        hoaDonService.deleteById(id);
        ra.addFlashAttribute("success", "Xóa thành công!");
        return "redirect:/admin/hoadon";
    }

    // Cập nhật trạng thái thanh toán
    @GetMapping("/capnhat/{id}")
    public String capNhatTrangThai(@PathVariable Integer id,
                                   @RequestParam String trangThai,
                                   RedirectAttributes ra) {
        HoaDon hd = hoaDonService.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn"));
        hd.setTrangThaiThanhToan(trangThai);
        hoaDonService.save(hd);
        ra.addFlashAttribute("success", "Cập nhật trạng thái thành công!");
        return "redirect:/admin/hoadon";
    }
}

