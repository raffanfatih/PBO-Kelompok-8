package com.kostify.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pengelola")
public class Pengelola {

    @Id
    @Column(name = "id_pengelola", length = 10)
    private String idPengelola;

    @Column(name = "nama_pengelola", nullable = false)
    private String namaPengelola;

    @Column(name = "no_telepon")
    private String noTelepon;

    @Column(name = "email")
    private String email;

    public Pengelola() {
    }

    public String getIdPengelola() {
        return idPengelola;
    }

    public void setIdPengelola(String idPengelola) {
        this.idPengelola = idPengelola;
    }

    public String getNamaPengelola() {
        return namaPengelola;
    }

    public void setNamaPengelola(String namaPengelola) {
        this.namaPengelola = namaPengelola;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}