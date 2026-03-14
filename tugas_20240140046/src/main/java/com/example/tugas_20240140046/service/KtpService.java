package com.example.tugas_20240140046.service;

import com.example.tugas_20240140046.entity.Ktp;
import java.util.List;

public interface KtpService {
    Ktp createKtp(Ktp ktp);
    List<Ktp> getAllKtp();
    Ktp getKtpById(Integer id);
    Ktp updateKtp(Integer id, Ktp ktp);
    void deleteKtp(Integer id);
}
