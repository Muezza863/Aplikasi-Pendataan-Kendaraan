package com.technical_test.aplikasi_data_kendaraan.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data // Menggunakan dependencies lombok untuk membuat getter dan setter otomatis
@Entity // Menandai kelas ini sebagai entitas JPA
@Table(name = "kendaraan") // Menentukan nama tabel di database

public class Kendaraan {
    @Id
    private String nomorRegistrasi; // Menandai atribut ini sebagai primary key
    
    @Column(name = "nama_pemilik")
    private String namaPemilik;
    
    @Column(name = "alamat")
    private String alamatPemilik;
    private String merkKendaraan;
    private Integer tahunPembuatan;
    private Integer kapasitasSilinder;
    private String warna;
    private String bahanBakar;

}