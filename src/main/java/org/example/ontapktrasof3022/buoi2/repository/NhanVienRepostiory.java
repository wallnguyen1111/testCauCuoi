package org.example.ontapktrasof3022.buoi2.repository;

import org.example.ontapktrasof3022.buoi2.model.NhanVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NhanVienRepostiory extends JpaRepository<NhanVien, Integer> {
}
