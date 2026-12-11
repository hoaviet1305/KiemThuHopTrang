package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "DAPAN")
public class DapAn {

    @Id
    @Column(name = "MaDA")
    private Integer maDA;

    @Column(name = "NoiDungDapAn", columnDefinition = "NVARCHAR(MAX)")
    private String noiDungDapAn;

    @Column(name = "IsCorrect")
    private Boolean isCorrect;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MaTN")
    private TracNghiem tracNghiem;

    public DapAn() {}

    public Integer getMaDA() { return maDA; }
    public void setMaDA(Integer maDA) { this.maDA = maDA; }

    public String getNoiDungDapAn() { return noiDungDapAn; }
    public void setNoiDungDapAn(String noiDungDapAn) { this.noiDungDapAn = noiDungDapAn; }

    public Boolean getIsCorrect() { return isCorrect; }
    public void setIsCorrect(Boolean isCorrect) { this.isCorrect = isCorrect; }

    public TracNghiem getTracNghiem() { return tracNghiem; }
    public void setTracNghiem(TracNghiem tracNghiem) { this.tracNghiem = tracNghiem; }
}
