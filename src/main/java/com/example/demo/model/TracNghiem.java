package com.example.demo.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TRACNGHIEM")
public class TracNghiem {

    @Id
    @Column(name = "MaTN")
    private Integer maTN;

    @Column(name = "NoiDungCauHoi", columnDefinition = "NVARCHAR(MAX)")
    private String noiDungCauHoi;

    @Column(name = "HinhAnh", columnDefinition = "VARCHAR(MAX)")
    private String hinhAnh;

    @Column(name = "LoiGiaiThich", columnDefinition = "NVARCHAR(MAX)")
    private String loiGiaiThich;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaBH")
    private BaiHoc baiHoc;

    @OneToMany(mappedBy = "tracNghiem", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<DapAn> dapAns = new ArrayList<>();

    public TracNghiem() {}

    public Integer getMaTN() { return maTN; }
    public void setMaTN(Integer maTN) { this.maTN = maTN; }

    public String getNoiDungCauHoi() { return noiDungCauHoi; }
    public void setNoiDungCauHoi(String noiDungCauHoi) { this.noiDungCauHoi = noiDungCauHoi; }

    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }

    public String getLoiGiaiThich() { return loiGiaiThich; }
    public void setLoiGiaiThich(String loiGiaiThich) { this.loiGiaiThich = loiGiaiThich; }

    public BaiHoc getBaiHoc() { return baiHoc; }
    public void setBaiHoc(BaiHoc baiHoc) { this.baiHoc = baiHoc; }

    public List<DapAn> getDapAns() { return dapAns; }
    public void setDapAns(List<DapAn> dapAns) { this.dapAns = dapAns; }
}
