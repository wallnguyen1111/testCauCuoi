package org.example.ontapktrasof3022.buoi1.service;

import org.example.ontapktrasof3022.buoi1.model.PhongBan;
import org.example.ontapktrasof3022.buoi1.repository.PhongBanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhongBanSerivce {
    @Autowired
    private PhongBanRepository phongBanRepository;

    public List<PhongBan> getAllPhongBans() {
        return phongBanRepository.findAll();
    }

    public PhongBan getPhongBanById(Integer id) {
        return phongBanRepository.findById(id).get();
    }

    public void themPhongBan(PhongBan phongBan) {
        phongBanRepository.save(phongBan);
    }

    public void suaPhongBan(PhongBan phongBan) {
        phongBanRepository.save(phongBan);
    }

    public void xoaPhongBan(Integer id) {
        phongBanRepository.deleteById(id);
    }

    public Page<PhongBan> phanTrang(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo , pageSize);
        return phongBanRepository.findAll(pageable);
    }

    public List<PhongBan> timkiem(String ten) {
        return phongBanRepository.findByTenContaining(ten);
    }
}
