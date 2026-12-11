package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TAINGUYEN")
public class TaiNguyen {

    @Id
    @Column(name = "MaTaiNguyen")
    private Integer maTaiNguyen;

    @Column(name = "TenTaiNguyen", length = 255)
    private String tenTaiNguyen;

    @Column(name = "LinkURL", columnDefinition = "VARCHAR(MAX)")
    private String linkURL;

    @Column(name = "DinhDang", length = 50)
    private String dinhDang;

    @Column(name = "DungLuong", length = 50)
    private String dungLuong;

    @Column(name = "HinhAnhPreview", columnDefinition = "VARCHAR(MAX)")
    private String hinhAnhPreview;

    @Column(name = "MoTa", columnDefinition = "NVARCHAR(MAX)")
    private String moTa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaBH")
    private BaiHoc baiHoc;

    public TaiNguyen() {}

    public Integer getMaTaiNguyen() { return maTaiNguyen; }
    public void setMaTaiNguyen(Integer maTaiNguyen) { this.maTaiNguyen = maTaiNguyen; }

    public String getTenTaiNguyen() { return tenTaiNguyen; }
    public void setTenTaiNguyen(String tenTaiNguyen) { this.tenTaiNguyen = tenTaiNguyen; }

    public String getLinkURL() { return linkURL; }
    public void setLinkURL(String linkURL) { this.linkURL = linkURL; }

    public String getDinhDang() { return dinhDang; }
    public void setDinhDang(String dinhDang) { this.dinhDang = dinhDang; }

    public String getDungLuong() { return dungLuong; }
    public void setDungLuong(String dungLuong) { this.dungLuong = dungLuong; }

    public String getHinhAnhPreview() { return hinhAnhPreview; }
    public void setHinhAnhPreview(String hinhAnhPreview) { this.hinhAnhPreview = hinhAnhPreview; }

    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }

    public BaiHoc getBaiHoc() { return baiHoc; }
    public void setBaiHoc(BaiHoc baiHoc) { this.baiHoc = baiHoc; }
}
