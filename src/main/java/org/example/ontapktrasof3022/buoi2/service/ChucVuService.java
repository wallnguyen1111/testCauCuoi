package org.example.ontapktrasof3022.buoi2.service;

import org.example.ontapktrasof3022.buoi2.model.ChucVu;
import org.example.ontapktrasof3022.buoi2.repository.ChucVuRepostiory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChucVuService {
    @Autowired
    private ChucVuRepostiory chucVuRepostiory;

    public List<ChucVu> getAllChucVu() {
        return chucVuRepostiory.findAll();
    }

    public ChucVu getChucVuById(Integer id) {
         return  chucVuRepostiory.findById(id).get();
    }
}
