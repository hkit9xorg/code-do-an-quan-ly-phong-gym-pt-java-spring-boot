// Code mẫu minh họa cấu trúc đồ án để tham khảo cách tổ chức thư mục, không phải source đầy đủ của sản phẩm. Bản đầy đủ kèm báo cáo Word, slide và hướng dẫn cài đặt xem tại https://hotrolaptrinh.github.io/

package vn.hotrolaptrinh.quanly.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.hotrolaptrinh.quanly.model.HoiVien;

@Repository
public interface HoiVienRepository extends JpaRepository<HoiVien, Long> {

    List<HoiVien> findByTenContainingIgnoreCaseOrderByNgayTaoDesc(String tuKhoa);

    List<HoiVien> findByTrangThaiTrueOrderByTenAsc();

    boolean existsByTenIgnoreCase(String ten);
}
