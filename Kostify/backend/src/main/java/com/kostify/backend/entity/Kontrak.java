package com.kostify.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "kontrak")
public class Kontrak {

    @Id
    @Column(name = "id_kontrak")
    private String idKontrak;

    @Column(name = "id_kamar")
    private String idKamar;

    @Column(name = "id_penghuni")
    private String idPenghuni;

    @Column(name = "tanggal_mulai")
    private LocalDate tanggalMulai;

    @Column(name = "tanggal_selesai")
    private LocalDate tanggalSelesai;

    @Column(name = "harga_sewa", precision = 12, scale = 2)
    private BigDecimal hargaSewa;

    @Column(name = "tanggal_jatuh_tempo")
    private LocalDate tanggalJatuhTempo;

    @Column(name = "status_kontrak")
    private String statusKontrak;

    public Kontrak() {}

    public String getIdKontrak() { return idKontrak; }
    public void setIdKontrak(String idKontrak) { this.idKontrak = idKontrak; }

    public String getIdKamar() { return idKamar; }
    public void setIdKamar(String idKamar) { this.idKamar = idKamar; }

    public String getIdPenghuni() { return idPenghuni; }
    public void setIdPenghuni(String idPenghuni) { this.idPenghuni = idPenghuni; }

    public LocalDate getTanggalMulai() { return tanggalMulai; }
    public void setTanggalMulai(LocalDate tanggalMulai) { this.tanggalMulai = tanggalMulai; }

    public LocalDate getTanggalSelesai() { return tanggalSelesai; }
    public void setTanggalSelesai(LocalDate tanggalSelesai) { this.tanggalSelesai = tanggalSelesai; }

    public BigDecimal getHargaSewa() { return hargaSewa; }
    public void setHargaSewa(BigDecimal hargaSewa) { this.hargaSewa = hargaSewa; }

    public LocalDate getTanggalJatuhTempo() { return tanggalJatuhTempo; }
    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) { this.tanggalJatuhTempo = tanggalJatuhTempo; }

    public String getStatusKontrak() { return statusKontrak; }
    public void setStatusKontrak(String statusKontrak) { this.statusKontrak = statusKontrak; }
}