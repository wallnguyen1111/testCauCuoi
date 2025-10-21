package org.example.ontapktrasof3022.buoi2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "nhan_vien")
public class NhanVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "ma_nhan_vien")
    @NotBlank(message = "khong duoc de trong manhanvien")
    private String maNhanVien;

    @Column(name = "ho_ten")
    @NotBlank(message = "khong duoc de trong hoten")
    private String hoTen;

    @Column(name = "ngay_sinh")
    private Date ngaySinh;

    @Column(name = "gioi_tinh")
    @NotNull(message = "khong duoc de trong gioitinh")
    private Integer gioiTinh;

    @Column(name = "email")
    private String email;

    @Column(name = "so_dien_thoai")
    @NotBlank(message = "khong duoc de trong sodienthoai")
    private String soDienThoai;

    @Column(name = "luong")
    private Float luong;

    @Column(name = "dia_chi")
    private String diaChi;

    @ManyToOne
    @JoinColumn(name = "id_chuc_vu", referencedColumnName = "id")
    private ChucVu chucVu;

}
