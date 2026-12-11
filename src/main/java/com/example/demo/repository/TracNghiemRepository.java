package com.example.demo.repository;

import com.example.demo.model.TracNghiem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TracNghiemRepository extends JpaRepository<TracNghiem, Integer> {
    List<TracNghiem> findByBaiHoc_MaBH(Integer maBH);
}
