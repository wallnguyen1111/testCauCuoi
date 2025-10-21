package org.example.ontapktrasof3022.buoi2.repository;

import org.example.ontapktrasof3022.buoi2.model.ChucVu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChucVuRepostiory extends JpaRepository<ChucVu, Integer> {
}
