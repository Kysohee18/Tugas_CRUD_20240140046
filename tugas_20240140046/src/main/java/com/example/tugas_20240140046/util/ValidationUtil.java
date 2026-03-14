package com.example.tugas_20240140046.util;

public class ValidationUtil {
    
    // validasi khusus statis untuk utilitas tambahan
    public static boolean isValidKtpLength(String ktp) {
        return ktp != null && ktp.matches("\\d{16}");
    }
}
