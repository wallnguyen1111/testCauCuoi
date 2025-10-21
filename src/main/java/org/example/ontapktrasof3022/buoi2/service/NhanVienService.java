package org.example.ontapktrasof3022.buoi2.service;

import org.example.ontapktrasof3022.buoi2.model.NhanVien;
import org.example.ontapktrasof3022.buoi2.repository.NhanVienRepostiory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NhanVienService {
    @Autowired
    private NhanVienRepostiory nhanVienRepostiory;

    public List<NhanVien> getAllNhanVien() {
        return nhanVienRepostiory.findAll();
    }

    public NhanVien getNhanVien(Integer id) {
        return nhanVienRepostiory.findById(id).get();
    }

    public void ThemNhanVien(NhanVien nhanVien) {
        System.out.println("ThemNhanVien called: " + nhanVien);
        nhanVienRepostiory.save(nhanVien);
    }

    public void SuaNhanVien(NhanVien nhanVien) {
        nhanVienRepostiory.save(nhanVien);
    }

    public void deleteNhanVien(Integer id) {
        nhanVienRepostiory.deleteById(id);
    }
}
