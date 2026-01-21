package com.technical_test.aplikasi_data_kendaraan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.technical_test.aplikasi_data_kendaraan.model.Kendaraan;
import com.technical_test.aplikasi_data_kendaraan.repository.KendaraanRepository;

@RestController
@RequestMapping("/api/kendaraan")
@CrossOrigin(origins = "*") // Mengizinkan akses lintas domain
public class KendaraanController {

    @Autowired
    private KendaraanRepository kendaraanRepository;

    @GetMapping
    public List<Kendaraan> getAllKendaraan(@RequestParam(required = false) String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return kendaraanRepository.searchKendaraan(keyword);
        } else {
            return kendaraanRepository.findAll();
        }
    }

    @PostMapping // Menambahkan data kendaraan baru
    public Kendaraan createKendaraan(@RequestBody Kendaraan kendaraan) {
        return kendaraanRepository.save(kendaraan);
    }

    @PutMapping("/{nomorRegistrasi}") // Memperbarui data kendaraan berdasarkan nomor registrasi
    public Kendaraan updateKendaraan(@PathVariable String nomorRegistrasi, @RequestBody Kendaraan kendaraanDetails) {
        Kendaraan kendaraan = kendaraanRepository.findById(nomorRegistrasi).orElseThrow();
        
        kendaraan.setNamaPemilik(kendaraanDetails.getNamaPemilik());
        kendaraan.setAlamatPemilik(kendaraanDetails.getAlamatPemilik());
        kendaraan.setMerkKendaraan(kendaraanDetails.getMerkKendaraan());
        kendaraan.setTahunPembuatan(kendaraanDetails.getTahunPembuatan());
        kendaraan.setKapasitasSilinder(kendaraanDetails.getKapasitasSilinder());
        kendaraan.setWarna(kendaraanDetails.getWarna());
        kendaraan.setBahanBakar(kendaraanDetails.getBahanBakar());
        
        return kendaraanRepository.save(kendaraan);
    }

    @DeleteMapping("/{nomorRegistrasi}") // Menghapus data kendaraan berdasarkan nomor registrasi
    public void deleteKendaraan(@PathVariable String nomorRegistrasi) {
        kendaraanRepository.deleteById(nomorRegistrasi);
    }

    @GetMapping("/{nomorRegistrasi}") // Mengambil data kendaraan berdasarkan nomor registrasi
    public Kendaraan getKendaraanById(@PathVariable String nomorRegistrasi) {
        return kendaraanRepository.findById(nomorRegistrasi).orElseThrow();
    }

}