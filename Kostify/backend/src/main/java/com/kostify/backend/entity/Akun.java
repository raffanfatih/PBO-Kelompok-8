package com.kostify.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "akun")
public class Akun {

    @Id
    @Column(name = "id_akun")
    private String idAkun;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "role")
    private String role;

    @Column(name = "id_penghuni")
    private String idPenghuni;

    @Column(name = "id_pengelola")
    private String idPengelola;

    public Akun() {}

    public String getIdAkun() { return idAkun; }
    public void setIdAkun(String idAkun) { this.idAkun = idAkun; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getIdPenghuni() { return idPenghuni; }
    public void setIdPenghuni(String idPenghuni) { this.idPenghuni = idPenghuni; }

    public String getIdPengelola() { return idPengelola; }
    public void setIdPengelola(String idPengelola) { this.idPengelola = idPengelola; }
}