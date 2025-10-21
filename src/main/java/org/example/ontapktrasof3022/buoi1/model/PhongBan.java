package org.example.ontapktrasof3022.buoi1.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "phong_ban")
public class PhongBan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "ma")
    private String ma;
    @Column(name = "ten")
    private String ten;
    @Column(name = "so_luong_phong_ban")
    private Integer soluongphongban;
    @Column(name = "so_luong_nhan_vien")
    private String soluongnhanvien;
    @Column(name = "ghi_chu")
    private String ghichu;
    @Column(name = "trang_thai")
    private Integer trangthai;
    @Column(name = "ngay_tao")
    private Date ngaytao;
    @Column(name = "ngay_chinh_sua")
    private Date ngaychinhsu;

    @ManyToOne
    @JoinColumn(name = "loai_phong_ban_id", referencedColumnName = "id")
    private LoaiPhongBan loaiPhongBan;

}
