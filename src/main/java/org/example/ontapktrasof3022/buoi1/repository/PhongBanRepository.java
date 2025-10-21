package org.example.ontapktrasof3022.buoi1.repository;

import org.example.ontapktrasof3022.buoi1.model.PhongBan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhongBanRepository extends JpaRepository<PhongBan, Integer> {
    // Query method
    public List<PhongBan> findByTenContaining(String ten);
}
