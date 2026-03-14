package com.example.tugas_20240140046.service.impl;

import com.example.tugas_20240140046.entity.Ktp;
import com.example.tugas_20240140046.repository.KtpRepository;
import com.example.tugas_20240140046.service.KtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KtpServiceImpl implements KtpService {

    @Autowired
    private KtpRepository ktpRepository;

    @Override
    public Ktp createKtp(Ktp ktp) {
        if (ktp.getNomorKtp() == null || !ktp.getNomorKtp().matches("\\d{16}")) {
            throw new RuntimeException("Nomor KTP harus 16 digit angka.");
        }
        if (ktpRepository.existsByNomorKtp(ktp.getNomorKtp())) {
            throw new RuntimeException("Nomor KTP sudah terdaftar");
        }
        return ktpRepository.save(ktp);
    }

    @Override
    public List<Ktp> getAllKtp() {
        return ktpRepository.findAll();
    }

    @Override
    public Ktp getKtpById(Integer id) {
        return ktpRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("KTP tidak ditemukan dengan id: " + id));
    }

    @Override
    public Ktp updateKtp(Integer id, Ktp ktpDetails) {
        Ktp ktp = getKtpById(id);
        
        // Cek jika nomorKtp diubah dan sudah dipakai
        if (!ktp.getNomorKtp().equals(ktpDetails.getNomorKtp()) && 
            ktpRepository.existsByNomorKtp(ktpDetails.getNomorKtp())) {
            throw new RuntimeException("Nomor KTP sudah terdaftar");
        }

        ktp.setNomorKtp(ktpDetails.getNomorKtp());
        ktp.setNamaLengkap(ktpDetails.getNamaLengkap());
        ktp.setAlamat(ktpDetails.getAlamat());
        ktp.setTanggalLahir(ktpDetails.getTanggalLahir());
        ktp.setJenisKelamin(ktpDetails.getJenisKelamin());

        return ktpRepository.save(ktp);
    }

    @Override
    public void deleteKtp(Integer id) {
        Ktp ktp = getKtpById(id);
        ktpRepository.delete(ktp);
    }
}
