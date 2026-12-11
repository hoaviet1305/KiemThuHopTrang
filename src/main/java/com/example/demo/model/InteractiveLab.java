package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "INTERACTIVE_LAB")
public class InteractiveLab {

    @Id
    @Column(name = "MaTH")
    private Integer maTH;

    @Column(name = "TenThucHanh", length = 255)
    private String tenThucHanh;

    @Column(name = "MoTaThucHanh", columnDefinition = "NVARCHAR(MAX)")
    private String moTaThucHanh;

    @Column(name = "TrangThaiBanDau", columnDefinition = "NVARCHAR(MAX)")
    private String trangThaiBanDau;

    @Column(name = "TrangThaiDung", columnDefinition = "NVARCHAR(MAX)")
    private String trangThaiDung;

    @Column(name = "GoiY", columnDefinition = "NVARCHAR(MAX)")
    private String goiY;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaBH")
    private BaiHoc baiHoc;

    public InteractiveLab() {}

    public Integer getMaTH() { return maTH; }
    public void setMaTH(Integer maTH) { this.maTH = maTH; }

    public String getTenThucHanh() { return tenThucHanh; }
    public void setTenThucHanh(String tenThucHanh) { this.tenThucHanh = tenThucHanh; }

    public String getMoTaThucHanh() { return moTaThucHanh; }
    public void setMoTaThucHanh(String moTaThucHanh) { this.moTaThucHanh = moTaThucHanh; }

    public String getTrangThaiBanDau() { return trangThaiBanDau; }
    public void setTrangThaiBanDau(String trangThaiBanDau) { this.trangThaiBanDau = trangThaiBanDau; }

    public String getTrangThaiDung() { return trangThaiDung; }
    public void setTrangThaiDung(String trangThaiDung) { this.trangThaiDung = trangThaiDung; }

    public String getGoiY() { return goiY; }
    public void setGoiY(String goiY) { this.goiY = goiY; }

    public BaiHoc getBaiHoc() { return baiHoc; }
    public void setBaiHoc(BaiHoc baiHoc) { this.baiHoc = baiHoc; }
}
