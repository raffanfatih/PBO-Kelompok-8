package com.kostify.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pembayaran")
public class Pembayaran {

    @Id
    @Column(name = "id_pembayaran")
    private String idPembayaran;

    @Column(name = "id_kontrak")
    private String idKontrak;

    @Column(name = "periode_bulan", nullable = false)
    private LocalDate periodeBulan;

    @Column(name = "tanggal_jatuh_tempo")
    private LocalDate tanggalJatuhTempo;

    @Column(name = "jumlah_tagihan", precision = 12, scale = 2)
    private BigDecimal jumlahTagihan;

    @Column(name = "jumlah_dibayar", precision = 12, scale = 2)
    private BigDecimal jumlahDibayar;

    @Column(name = "tanggal_bayar")
    private LocalDate tanggalBayar;

    @Column(name = "status_pembayaran")
    private String statusPembayaran;

    public Pembayaran() {}

    public String getIdPembayaran() { return idPembayaran; }
    public void setIdPembayaran(String idPembayaran) { this.idPembayaran = idPembayaran; }

    public String getIdKontrak() { return idKontrak; }
    public void setIdKontrak(String idKontrak) { this.idKontrak = idKontrak; }

    public LocalDate getPeriodeBulan() { return periodeBulan; }
    public void setPeriodeBulan(LocalDate periodeBulan) { this.periodeBulan = periodeBulan; }

    public LocalDate getTanggalJatuhTempo() { return tanggalJatuhTempo; }
    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) { this.tanggalJatuhTempo = tanggalJatuhTempo; }

    public BigDecimal getJumlahTagihan() { return jumlahTagihan; }
    public void setJumlahTagihan(BigDecimal jumlahTagihan) { this.jumlahTagihan = jumlahTagihan; }

    public BigDecimal getJumlahDibayar() { return jumlahDibayar; }
    public void setJumlahDibayar(BigDecimal jumlahDibayar) { this.jumlahDibayar = jumlahDibayar; }

    public LocalDate getTanggalBayar() { return tanggalBayar; }
    public void setTanggalBayar(LocalDate tanggalBayar) { this.tanggalBayar = tanggalBayar; }

    public String getStatusPembayaran() { return statusPembayaran; }
    public void setStatusPembayaran(String statusPembayaran) { this.statusPembayaran = statusPembayaran; }
}