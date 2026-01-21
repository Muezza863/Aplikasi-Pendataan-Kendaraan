-- Buat tabel kendaraan untuk menyimpan informasi kendaraan
CREATE TABLE kendaraan (
    nomor_registrasi VARCHAR(15) NOT NULL,
    nama_pemilik VARCHAR(100) NOT NULL,
    alamat TEXT,
    merk_kendaraan VARCHAR(50),
    tahun_pembuatan INT,
    kapasitas_silinder INT,
    warna VARCHAR(20),
    bahan_bakar VARCHAR(20),
    
    PRIMARY KEY (nomor_registrasi)
);

-- Tambah data awal ke tabel kendaraan sesuai contoh
INSERT INTO kendaraan (nomor_registrasi, nama_pemilik, alamat, merk_kendaraan, tahun_pembuatan, kapasitas_silinder, warna, bahan_bakar) VALUES ('B-7763-TXY', 'Lionel Messi', 'Jl. Merdeka No. 10', 'Honda PCX', 2018, 150, 'Hitam', 'Bensin');
INSERT INTO kendaraan (nomor_registrasi, nama_pemilik, alamat, merk_kendaraan, tahun_pembuatan, kapasitas_silinder, warna, bahan_bakar) VALUES ('B-1678-BDG', 'Cristiano Ronaldo', 'Jl. Sudirman No. 20', 'Honda Vario', 2020, 150, 'Merah', 'Bensin');
INSERT INTO kendaraan (nomor_registrasi, nama_pemilik, alamat, merk_kendaraan, tahun_pembuatan, kapasitas_silinder, warna, bahan_bakar) VALUES ('B-3461-UPQ', 'Bambang Pamungkas', 'Jl. Semenanjung No. 12', 'Honda Beat', 2019, 125, 'Biru', 'Bensin');
INSERT INTO kendaraan (nomor_registrasi, nama_pemilik, alamat, merk_kendaraan, tahun_pembuatan, kapasitas_silinder, warna, bahan_bakar) VALUES ('B-3110-BGT', 'Natasha Romanov', 'Jl. Bukit Duri No. 5', 'Honda Scoopy', 2020, 125, 'Hitam', 'Bensin');
INSERT INTO kendaraan (nomor_registrasi, nama_pemilik, alamat, merk_kendaraan, tahun_pembuatan, kapasitas_silinder, warna, bahan_bakar) VALUES ('B-7829-TYP', 'Entis Siti Jubaidah', 'Jl. Harapan Indah No. 18', 'Honda Beat', 2019, 125, 'Merah', 'Bensin');