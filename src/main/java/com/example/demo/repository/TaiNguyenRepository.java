package com.example.demo.repository;

import com.example.demo.model.TaiNguyen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaiNguyenRepository extends JpaRepository<TaiNguyen, Integer> {
    List<TaiNguyen> findByBaiHoc_MaBH(Integer maBH);
}
