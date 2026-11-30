package com.kostify.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "keluhan")
public class Keluhan {

    @Id
    @Column(name = "id_keluhan")
    private String idKeluhan;

    @Column(name = "id_kontrak")
    private String idKontrak;

    @Column(name = "tanggal_keluhan", nullable = false)
    private LocalDate tanggalKeluhan;

    @Column(name = "kategori")
    private String kategori;

    @Column(name = "deskripsi", columnDefinition = "TEXT")
    private String deskripsi;

    @Column(name = "status_penanganan")
    private String statusPenanganan;

    @Column(name = "tanggal_selesai")
    private LocalDate tanggalSelesai;

    public Keluhan() {}

    public String getIdKeluhan() { return idKeluhan; }
    public void setIdKeluhan(String idKeluhan) { this.idKeluhan = idKeluhan; }

    public String getIdKontrak() { return idKontrak; }
    public void setIdKontrak(String idKontrak) { this.idKontrak = idKontrak; }

    public LocalDate getTanggalKeluhan() { return tanggalKeluhan; }
    public void setTanggalKeluhan(LocalDate tanggalKeluhan) { this.tanggalKeluhan = tanggalKeluhan; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public String getStatusPenanganan() { return statusPenanganan; }
    public void setStatusPenanganan(String statusPenanganan) { this.statusPenanganan = statusPenanganan; }

    public LocalDate getTanggalSelesai() { return tanggalSelesai; }
    public void setTanggalSelesai(LocalDate tanggalSelesai) { this.tanggalSelesai = tanggalSelesai; }
}