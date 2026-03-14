package com.example.tugas_20240140046.controller;

import com.example.tugas_20240140046.entity.Ktp;
import com.example.tugas_20240140046.service.KtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ktp")
@CrossOrigin(origins = "*") // Mengizinkan akses dari Client-side
public class KtpController {
    
    @Autowired
    private KtpService ktpService;

    @PostMapping
    public ResponseEntity<?> addKtp(@RequestBody Ktp ktp) {
        try {
            return ResponseEntity.ok(ktpService.createKtp(ktp));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Ktp>> getAllKtp() {
        return ResponseEntity.ok(ktpService.getAllKtp());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getKtpById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(ktpService.getKtpById(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateKtp(@PathVariable Integer id, @RequestBody Ktp ktp) {
        try {
            return ResponseEntity.ok(ktpService.updateKtp(id, ktp));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteKtp(@PathVariable Integer id) {
        try {
            ktpService.deleteKtp(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
