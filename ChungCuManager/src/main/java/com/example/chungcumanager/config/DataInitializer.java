package com.example.chungcumanager.config;

import com.example.chungcumanager.entity.*;
import com.example.chungcumanager.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final TaiKhoanRepository taiKhoanRepository;
    private final CanHoRepository canHoRepository;
    private final CuDanRepository cuDanRepository;
    private final HoaDonRepository hoaDonRepository;
    private final PhanAnhRepository phanAnhRepository;
    private final ThongBaoRepository thongBaoRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Tạo căn hộ mẫu
        CanHo canHo1 = canHoRepository.findByMaCanHo("A101").orElseGet(() -> {
            CanHo c = new CanHo();
            c.setMaCanHo("A101"); c.setTang(1); c.setDienTich(65.5); c.setTrangThai("Đang sử dụng");
            return canHoRepository.save(c);
        });
        CanHo canHo2 = canHoRepository.findByMaCanHo("B202").orElseGet(() -> {
            CanHo c = new CanHo();
            c.setMaCanHo("B202"); c.setTang(2); c.setDienTich(80.0); c.setTrangThai("Đang sử dụng");
            return canHoRepository.save(c);
        });

        // Tạo tài khoản admin
        if (taiKhoanRepository.findByUsername("admin").isEmpty()) {
            TaiKhoan admin = new TaiKhoan();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setRole("ADMIN");
            taiKhoanRepository.save(admin);
            System.out.println(">>> Tạo tài khoản: admin / 123456");
        }

        // Tạo tài khoản resident
        if (taiKhoanRepository.findByUsername("resident").isEmpty()) {
            TaiKhoan resident = new TaiKhoan();
            resident.setUsername("resident");
            resident.setPassword(passwordEncoder.encode("123456"));
            resident.setRole("RESIDENT");
            resident.setCanHo(canHo1);
            taiKhoanRepository.save(resident);
            System.out.println(">>> Tạo tài khoản: resident / 123456");
        }

        // Cư dân mẫu
        if (cuDanRepository.findByCanHoId(canHo1.getId()).isEmpty()) {
            CuDan cd = new CuDan();
            cd.setHoTen("Nguyễn Văn An"); cd.setCccd("001234567890");
            cd.setSdt("0901234567"); cd.setEmail("an@email.com"); cd.setCanHo(canHo1);
            cuDanRepository.save(cd);
        }

        // Hóa đơn mẫu
        if (!hoaDonRepository.existsByCanHoIdAndThangAndNam(canHo1.getId(), 1, 2025)) {
            HoaDon hd = new HoaDon();
            hd.setCanHo(canHo1); hd.setThang(1); hd.setNam(2025);
            hd.setSoTien(1500000.0); hd.setNgayTao(LocalDate.of(2025, 1, 5));
            hd.setTrangThaiThanhToan("DA_DONG");
            hoaDonRepository.save(hd);
        }
        if (!hoaDonRepository.existsByCanHoIdAndThangAndNam(canHo1.getId(), 2, 2025)) {
            HoaDon hd = new HoaDon();
            hd.setCanHo(canHo1); hd.setThang(2); hd.setNam(2025);
            hd.setSoTien(1500000.0); hd.setNgayTao(LocalDate.of(2025, 2, 5));
            hd.setTrangThaiThanhToan("CHUA_DONG");
            hoaDonRepository.save(hd);
        }

        // Phản ánh mẫu
        if (phanAnhRepository.findByCanHoId(canHo1.getId()).isEmpty()) {
            PhanAnh pa = new PhanAnh();
            pa.setCanHo(canHo1); pa.setNoiDung("Thang máy tầng 1 bị hỏng.");
            pa.setNgayGui(LocalDate.now()); pa.setTrangThaiXuLy("Chưa xử lý");
            phanAnhRepository.save(pa);
        }

        // Thông báo mẫu
        if (thongBaoRepository.count() == 0) {
            ThongBao tb = new ThongBao();
            tb.setTieuDe("Thông báo nộp phí tháng 2/2025");
            tb.setNoiDung("Hạn nộp phí dịch vụ tháng 2/2025 là ngày 15/02/2025.");
            tb.setNgayDang(LocalDate.now()); tb.setNguoiDang("Ban Quản Lý");
            thongBaoRepository.save(tb);
        }
    }
}
