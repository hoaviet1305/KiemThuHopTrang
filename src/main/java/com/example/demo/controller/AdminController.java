package com.example.demo.controller;

import com.example.demo.config.AdminAuthFilter;
import com.example.demo.model.*;
import com.example.demo.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class AdminController {

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:admin123}")
    private String adminPassword;

    private final DanhMucRepository danhMucRepo;
    private final BaiHocRepository baiHocRepo;
    private final InteractiveLabRepository labRepo;
    private final TaiNguyenRepository taiNguyenRepo;
    private final TracNghiemRepository tracNghiemRepo;

    public AdminController(DanhMucRepository danhMucRepo,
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

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (Boolean.TRUE.equals(session.getAttribute(AdminAuthFilter.ADMIN_SESSION_KEY))) {
            return "redirect:/admin";
        }
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam("username") String username,
                          @RequestParam("password") String password,
                          HttpSession session,
                          Model model) {
        if (adminUsername.equals(username) && adminPassword.equals(password)) {
            session.setAttribute(AdminAuthFilter.ADMIN_SESSION_KEY, true);
            session.setAttribute("ADMIN_USER", username);
            return "redirect:/admin";
        }
        model.addAttribute("error", "Tên đăng nhập hoặc mật khẩu không chính xác!");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        model.addAttribute("danhMucs", danhMucRepo.findAll());
        model.addAttribute("baiHocs", baiHocRepo.findAllByOrderByNgayDangDesc());
        model.addAttribute("labs", labRepo.findAll());
        model.addAttribute("taiNguyens", taiNguyenRepo.findAll());
        model.addAttribute("tracNghiems", tracNghiemRepo.findAll());
        return "admin/index";
    }

    @PostMapping("/admin/danhmuc/save")
    public String saveDanhMuc(@RequestParam("maDM") Integer maDM,
                              @RequestParam("tenDanhMuc") String tenDanhMuc,
                              @RequestParam(value = "iconURL", defaultValue = "fa-folder") String iconURL) {
        DanhMuc dm = danhMucRepo.findById(maDM).orElse(new DanhMuc());
        dm.setMaDM(maDM);
        dm.setTenDanhMuc(tenDanhMuc);
        dm.setIconURL(iconURL);
        danhMucRepo.save(dm);
        return "redirect:/admin";
    }

    @PostMapping("/admin/danhmuc/delete/{id}")
    public String deleteDanhMuc(@PathVariable("id") Integer id) {
        danhMucRepo.deleteById(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/baihoc/save")
    public String saveBaiHoc(@RequestParam("maBH") Integer maBH,
                             @RequestParam("tenBH") String tenBH,
                             @RequestParam("noiDungBH") String noiDungBH,
                             @RequestParam(value = "linkURL", required = false) String linkURL,
                             @RequestParam(value = "hinhAnh", required = false) String hinhAnh,
                             @RequestParam("maDM") Integer maDM) {
        BaiHoc bh = baiHocRepo.findById(maBH).orElse(new BaiHoc());
        bh.setMaBH(maBH);
        bh.setTenBH(tenBH);
        bh.setNoiDungBH(noiDungBH);
        bh.setLinkURL(linkURL);
        bh.setHinhAnh(hinhAnh);
        if (bh.getNgayDang() == null) {
            bh.setNgayDang(LocalDateTime.now());
        }
        danhMucRepo.findById(maDM).ifPresent(bh::setDanhMuc);
        baiHocRepo.save(bh);
        return "redirect:/admin";
    }

    @PostMapping("/admin/baihoc/delete/{id}")
    public String deleteBaiHoc(@PathVariable("id") Integer id) {
        baiHocRepo.deleteById(id);
        return "redirect:/admin";
    }

    @PostMapping("/admin/lab/save")
    public String saveLab(@RequestParam("maTH") Integer maTH,
                          @RequestParam("tenThucHanh") String tenThucHanh,
                          @RequestParam("moTaThucHanh") String moTaThucHanh,
                          @RequestParam("trangThaiBanDau") String trangThaiBanDau,
                          @RequestParam("trangThaiDung") String trangThaiDung,
                          @RequestParam(value = "goiY", required = false) String goiY,
                          @RequestParam("maBH") Integer maBH) {
        InteractiveLab lab = labRepo.findById(maTH).orElse(new InteractiveLab());
        lab.setMaTH(maTH);
        lab.setTenThucHanh(tenThucHanh);
        lab.setMoTaThucHanh(moTaThucHanh);
        lab.setTrangThaiBanDau(trangThaiBanDau);
        lab.setTrangThaiDung(trangThaiDung);
        lab.setGoiY(goiY);
        baiHocRepo.findById(maBH).ifPresent(lab::setBaiHoc);
        labRepo.save(lab);
        return "redirect:/admin";
    }

    @PostMapping("/admin/lab/delete/{id}")
    public String deleteLab(@PathVariable("id") Integer id) {
        labRepo.deleteById(id);
        return "redirect:/admin";
    }
}
