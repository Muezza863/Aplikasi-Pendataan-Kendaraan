package com.technical_test.aplikasi_data_kendaraan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.technical_test.aplikasi_data_kendaraan.model.Kendaraan;

@Repository
public interface KendaraanRepository extends JpaRepository<Kendaraan, String> {

    @Query("SELECT k FROM Kendaraan k WHERE " + "LOWER(k.nomorRegistrasi) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(k.namaPemilik) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(k.merkKendaraan) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(k.warna) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Kendaraan> searchKendaraan(@Param("keyword") String keyword);
}