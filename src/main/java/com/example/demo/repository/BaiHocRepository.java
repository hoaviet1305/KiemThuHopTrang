package com.example.demo.repository;

import com.example.demo.model.BaiHoc;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BaiHocRepository extends JpaRepository<BaiHoc, Integer> {
    List<BaiHoc> findByDanhMuc_MaDMOrderByNgayDangDesc(Integer maDM);
    List<BaiHoc> findByTenBHContainingIgnoreCaseOrNoiDungBHContainingIgnoreCase(String tenBH, String noiDungBH);
    List<BaiHoc> findAllByOrderByNgayDangDesc();
}
