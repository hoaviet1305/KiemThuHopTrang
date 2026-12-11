package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "BAIHOC")
public class BaiHoc {

    @Id
    @Column(name = "MaBH")
    private Integer maBH;

    @Column(name = "TenBH", length = 255)
    private String tenBH;

    @Column(name = "NoiDungBH", columnDefinition = "NVARCHAR(MAX)")
    private String noiDungBH;

    @Column(name = "LinkURL", columnDefinition = "VARCHAR(MAX)")
    private String linkURL;

    @Column(name = "HinhAnh", columnDefinition = "VARCHAR(MAX)")
    private String hinhAnh;

    @Column(name = "NgayDang")
    private LocalDateTime ngayDang;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MaDM")
    private DanhMuc danhMuc;

    @OneToMany(mappedBy = "baiHoc", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InteractiveLab> interactiveLabs = new ArrayList<>();

    @OneToMany(mappedBy = "baiHoc", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaiNguyen> taiNguyens = new ArrayList<>();

    @OneToMany(mappedBy = "baiHoc", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TracNghiem> tracNghiems = new ArrayList<>();

    public BaiHoc() {}

    public Integer getMaBH() { return maBH; }
    public void setMaBH(Integer maBH) { this.maBH = maBH; }

    public String getTenBH() { return tenBH; }
    public void setTenBH(String tenBH) { this.tenBH = tenBH; }

    public String getNoiDungBH() { return noiDungBH; }
    public void setNoiDungBH(String noiDungBH) { this.noiDungBH = noiDungBH; }

    public String getLinkURL() { return linkURL; }
    public void setLinkURL(String linkURL) { this.linkURL = linkURL; }

    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }

    public LocalDateTime getNgayDang() { return ngayDang; }
    public void setNgayDang(LocalDateTime ngayDang) { this.ngayDang = ngayDang; }

    public DanhMuc getDanhMuc() { return danhMuc; }
    public void setDanhMuc(DanhMuc danhMuc) { this.danhMuc = danhMuc; }

    public List<InteractiveLab> getInteractiveLabs() { return interactiveLabs; }
    public void setInteractiveLabs(List<InteractiveLab> interactiveLabs) { this.interactiveLabs = interactiveLabs; }

    public List<TaiNguyen> getTaiNguyens() { return taiNguyens; }
    public void setTaiNguyens(List<TaiNguyen> taiNguyens) { this.taiNguyens = taiNguyens; }

    public List<TracNghiem> getTracNghiems() { return tracNghiems; }
    public void setTracNghiems(List<TracNghiem> tracNghiems) { this.tracNghiems = tracNghiems; }
}
