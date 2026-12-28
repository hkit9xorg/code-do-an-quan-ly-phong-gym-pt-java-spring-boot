// Code mẫu minh họa cấu trúc đồ án để tham khảo cách tổ chức thư mục, không phải source đầy đủ của sản phẩm. Bản đầy đủ kèm báo cáo Word, slide và hướng dẫn cài đặt xem tại https://hotrolaptrinh.github.io/

package vn.hotrolaptrinh.quanly.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.hotrolaptrinh.quanly.model.HoiVien;
import vn.hotrolaptrinh.quanly.service.HoiVienService;

@RestController
@RequestMapping("/api/hoi-vien")
public class HoiVienController {

    private final HoiVienService service;

    public HoiVienController(HoiVienService service) {
        this.service = service;
    }

    @GetMapping
    public List<HoiVien> danhSach(@RequestParam(required = false) String q) {
        return service.timKiem(q);
    }

    @GetMapping("/{id}")
    public HoiVien chiTiet(@PathVariable Long id) {
        return service.layTheoId(id);
    }

    @PostMapping
    public ResponseEntity<HoiVien> them(@RequestBody HoiVien duLieu) {
        return ResponseEntity.ok(service.luu(duLieu));
    }

    @PutMapping("/{id}")
    public HoiVien capNhat(@PathVariable Long id, @RequestBody HoiVien duLieu) {
        HoiVien hienTai = service.layTheoId(id);
        hienTai.setTen(duLieu.getTen());
        hienTai.setMoTa(duLieu.getMoTa());
        hienTai.setGia(duLieu.getGia());
        hienTai.setSoLuong(duLieu.getSoLuong());
        hienTai.setTrangThai(duLieu.getTrangThai());
        return service.luu(hienTai);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> xoa(@PathVariable Long id) {
        service.xoa(id);
        return ResponseEntity.noContent().build();
    }
}
