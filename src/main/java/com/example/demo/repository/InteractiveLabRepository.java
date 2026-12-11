package com.example.demo.repository;

import com.example.demo.model.InteractiveLab;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InteractiveLabRepository extends JpaRepository<InteractiveLab, Integer> {
    List<InteractiveLab> findByBaiHoc_MaBH(Integer maBH);
}
