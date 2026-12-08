package com.kostify.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "kamar")
public class Kamar {

    @Id
    @Column(name = "id_kamar", length = 10)
    private String idKamar;

    @Column(name = "lokasi", length = 255)
    private String lokasi;

    @Column(name = "luas_sewaan", precision = 8, scale = 2)
    private BigDecimal luasSewaan;

    @Column(name = "jumlah_kamar")
    private Integer jumlahKamar;

    @Column(name = "harga_bulanan", precision = 12, scale = 2)
    private BigDecimal hargaBulanan;

    @Column(name = "fasilitas", columnDefinition = "TEXT")
    private String fasilitas;

    @Column(name = "status_kamar", length = 30)
    private String statusKamar;

    public Kamar() {
    }

    public String getIdKamar() {
        return idKamar;
    }

    public void setIdKamar(String idKamar) {
        this.idKamar = idKamar;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public BigDecimal getLuasSewaan() {
        return luasSewaan;
    }

    public void setLuasSewaan(BigDecimal luasSewaan) {
        this.luasSewaan = luasSewaan;
    }

    public Integer getJumlahKamar() {
        return jumlahKamar;
    }

    public void setJumlahKamar(Integer jumlahKamar) {
        this.jumlahKamar = jumlahKamar;
    }

    public BigDecimal getHargaBulanan() {
        return hargaBulanan;
    }

    public void setHargaBulanan(BigDecimal hargaBulanan) {
        this.hargaBulanan = hargaBulanan;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    public String getStatusKamar() {
        return statusKamar;
    }

    public void setStatusKamar(String statusKamar) {
        this.statusKamar = statusKamar;
    }
}
