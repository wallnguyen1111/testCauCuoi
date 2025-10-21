package org.example.ontapktrasof3022.buoi1.service;

import org.example.ontapktrasof3022.buoi1.model.LoaiPhongBan;
import org.example.ontapktrasof3022.buoi1.repository.LoaiPhongBanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoaiPhongBanService {
    @Autowired
    private LoaiPhongBanRepository loaiPhongBanRepository;

    public List<LoaiPhongBan> getAllLoaiPhongBan() {
        return loaiPhongBanRepository.findAll();
    }

    public LoaiPhongBan getLoaiPhongBanById(Integer id) {
        return loaiPhongBanRepository.findById(id).get();
    }
}
