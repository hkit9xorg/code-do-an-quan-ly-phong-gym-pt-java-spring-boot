// Code mẫu minh họa cấu trúc đồ án để tham khảo cách tổ chức thư mục, không phải source đầy đủ của sản phẩm. Bản đầy đủ kèm báo cáo Word, slide và hướng dẫn cài đặt xem tại https://hotrolaptrinh.github.io/

package vn.hotrolaptrinh.quanly.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "hoi_vien")
public class HoiVien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String ten;

    @Column(columnDefinition = "TEXT")
    private String moTa;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal gia = BigDecimal.ZERO;

    @Column(nullable = false)
    private Integer soLuong = 0;

    @Column(nullable = false)
    private Boolean trangThai = true;

    private LocalDateTime ngayTao = LocalDateTime.now();

    public HoiVien() {
    }

    public HoiVien(String ten, String moTa, BigDecimal gia, Integer soLuong) {
        this.ten = ten;
        this.moTa = moTa;
        this.gia = gia;
        this.soLuong = soLuong;
    }

    public Long getId() { return id; }
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public BigDecimal getGia() { return gia; }
    public void setGia(BigDecimal gia) { this.gia = gia; }
    public Integer getSoLuong() { return soLuong; }
    public void setSoLuong(Integer soLuong) { this.soLuong = soLuong; }
    public Boolean getTrangThai() { return trangThai; }
    public void setTrangThai(Boolean trangThai) { this.trangThai = trangThai; }
    public LocalDateTime getNgayTao() { return ngayTao; }
}
