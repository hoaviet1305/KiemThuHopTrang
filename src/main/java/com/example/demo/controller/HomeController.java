package com.example.demo.controller;

import com.example.demo.model.BaiHoc;
import com.example.demo.model.DanhMuc;
import com.example.demo.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class HomeController {

    private final DanhMucRepository danhMucRepo;
    private final BaiHocRepository baiHocRepo;
    private final InteractiveLabRepository labRepo;
    private final TaiNguyenRepository taiNguyenRepo;
    private final TracNghiemRepository tracNghiemRepo;

    public HomeController(DanhMucRepository danhMucRepo,
                          BaiHocRepository baiHocRepo,
                          InteractiveLabRepository labRepo,
                          TaiNguyenRepository taiNguyenRepo,
                          TracNghiemRepository tracNghiemRepo) {
        this.danhMucRepo = danhMucRepo;
        this.baiHocRepo = baiHocRepo;
        this.labRepo = labRepo;
        this.taiNguyenRepo = taiNguyenRepo;
        this.tracNghiemRepo = tracNghiemRepo;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "q", required = false) String query, Model model) {
        List<DanhMuc> danhMucs = danhMucRepo.findAll();
        List<BaiHoc> baiHocs;
        if (query != null && !query.trim().isEmpty()) {
            baiHocs = baiHocRepo.findByTenBHContainingIgnoreCaseOrNoiDungBHContainingIgnoreCase(query.trim(), query.trim());
        } else {
            baiHocs = baiHocRepo.findAllByOrderByNgayDangDesc();
        }
        model.addAttribute("danhMucs", danhMucs);
        model.addAttribute("baiHocs", baiHocs);
        model.addAttribute("searchQuery", query == null ? "" : query);
        model.addAttribute("totalLabs", labRepo.count());
        model.addAttribute("totalQuizzes", tracNghiemRepo.count());
        model.addAttribute("totalResources", taiNguyenRepo.count());
        return "home";
    }

    @GetMapping("/danhmuc/{id}")
    public String byDanhMuc(@PathVariable("id") Integer id, Model model) {
        List<DanhMuc> danhMucs = danhMucRepo.findAll();
        Optional<DanhMuc> selectedDm = danhMucRepo.findById(id);
        List<BaiHoc> baiHocs = baiHocRepo.findByDanhMuc_MaDMOrderByNgayDangDesc(id);

        model.addAttribute("danhMucs", danhMucs);
        model.addAttribute("selectedDanhMuc", selectedDm.orElse(null));
        model.addAttribute("baiHocs", baiHocs);
        model.addAttribute("activeCategoryId", id);
        return "baihoc-list";
    }

    @GetMapping("/baihoc/{id}")
    public String detailBaiHoc(@PathVariable("id") Integer id, Model model) {
        Optional<BaiHoc> opt = baiHocRepo.findById(id);
        if (opt.isEmpty()) {
            return "redirect:/";
        }
        BaiHoc baiHoc = opt.get();
        model.addAttribute("danhMucs", danhMucRepo.findAll());
        model.addAttribute("baiHoc", baiHoc);
        model.addAttribute("labs", labRepo.findByBaiHoc_MaBH(id));
        model.addAttribute("taiNguyens", taiNguyenRepo.findByBaiHoc_MaBH(id));
        model.addAttribute("tracNghiems", tracNghiemRepo.findByBaiHoc_MaBH(id));
        return "baihoc-detail";
    }
}
