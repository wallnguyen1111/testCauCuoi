package org.example.ontapktrasof3022.buoi1.repository;

import org.example.ontapktrasof3022.buoi1.model.LoaiPhongBan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoaiPhongBanRepository extends JpaRepository<LoaiPhongBan, Integer> {
}
