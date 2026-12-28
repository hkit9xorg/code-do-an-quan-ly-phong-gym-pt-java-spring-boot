// Code mẫu minh họa cấu trúc đồ án để tham khảo cách tổ chức thư mục, không phải source đầy đủ của sản phẩm. Bản đầy đủ kèm báo cáo Word, slide và hướng dẫn cài đặt xem tại https://hotrolaptrinh.github.io/

package vn.hotrolaptrinh.quanly.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.hotrolaptrinh.quanly.model.HoiVien;
import vn.hotrolaptrinh.quanly.repository.HoiVienRepository;

@Service
@Transactional
public class HoiVienService {

    private final HoiVienRepository repository;

    public HoiVienService(HoiVienRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<HoiVien> timKiem(String tuKhoa) {
        if (tuKhoa == null || tuKhoa.isBlank()) {
            return repository.findAll();
        }
        return repository.findByTenContainingIgnoreCaseOrderByNgayTaoDesc(tuKhoa.trim());
    }

    @Transactional(readOnly = true)
    public HoiVien layTheoId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy hội viên phòng gym: " + id));
    }

    public HoiVien luu(HoiVien duLieu) {
        if (duLieu.getTen() == null || duLieu.getTen().isBlank()) {
            throw new IllegalArgumentException("Tên hội viên phòng gym không được để trống.");
        }
        if (duLieu.getSoLuong() != null && duLieu.getSoLuong() < 0) {
            throw new IllegalArgumentException("Số lượng không được âm.");
        }
        return repository.save(duLieu);
    }

    public void xoa(Long id) {
        repository.deleteById(id);
    }
}
