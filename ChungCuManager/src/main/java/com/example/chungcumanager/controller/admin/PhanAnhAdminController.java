package com.example.chungcumanager.controller.admin;

import com.example.chungcumanager.entity.PhanAnh;
import com.example.chungcumanager.service.PhanAnhService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/phananh")
@RequiredArgsConstructor
public class PhanAnhAdminController {

    private final PhanAnhService phanAnhService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("phanAnhList", phanAnhService.findAll());
        return "admin/phananh/list";
    }

    @GetMapping("/updateStatus/{id}")
    public String updateStatusForm(@PathVariable Integer id, Model model) {
        model.addAttribute("phanAnh", phanAnhService.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phản ánh")));
        return "admin/phananh/updateStatus";
    }

    @PostMapping("/updateStatus/{id}")
    public String updateStatus(@PathVariable Integer id,
                               @RequestParam String trangThaiXuLy,
                               RedirectAttributes ra) {
        PhanAnh pa = phanAnhService.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phản ánh"));
        pa.setTrangThaiXuLy(trangThaiXuLy);
        phanAnhService.save(pa);
        ra.addFlashAttribute("success", "Cập nhật trạng thái thành công!");
        return "redirect:/admin/phananh";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        phanAnhService.deleteById(id);
        ra.addFlashAttribute("success", "Xóa thành công!");
        return "redirect:/admin/phananh";
    }
}
