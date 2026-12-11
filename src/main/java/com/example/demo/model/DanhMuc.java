package com.example.demo.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "DANHMUC")
public class DanhMuc {

    @Id
    @Column(name = "MaDM")
    private Integer maDM;

    @Column(name = "TenDanhMuc", length = 255)
    private String tenDanhMuc;

    @Column(name = "IconURL", columnDefinition = "VARCHAR(MAX)")
    private String iconURL;

    @OneToMany(mappedBy = "danhMuc", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<BaiHoc> baiHocs = new ArrayList<>();

    public DanhMuc() {}

    public DanhMuc(Integer maDM, String tenDanhMuc, String iconURL) {
        this.maDM = maDM;
        this.tenDanhMuc = tenDanhMuc;
        this.iconURL = iconURL;
    }

    public Integer getMaDM() { return maDM; }
    public void setMaDM(Integer maDM) { this.maDM = maDM; }

    public String getTenDanhMuc() { return tenDanhMuc; }
    public void setTenDanhMuc(String tenDanhMuc) { this.tenDanhMuc = tenDanhMuc; }

    public String getIconURL() { return iconURL; }
    public void setIconURL(String iconURL) { this.iconURL = iconURL; }

    public List<BaiHoc> getBaiHocs() { return baiHocs; }
    public void setBaiHocs(List<BaiHoc> baiHocs) { this.baiHocs = baiHocs; }
}
