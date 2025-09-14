package com.rcoem.sms.interfaces;

import com.rcoem.sms.application.dto.AdminDetails;
import com.rcoem.sms.application.services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/admins")
public class AdminController {
    @Autowired
    AdminService adminService;

    @PostMapping
    public ResponseEntity addAdmin(@RequestBody AdminDetails adminDetails) {
        AdminDetails inserted = adminService.createAdmin(adminDetails);
        return ResponseEntity.created(URI.create("/admins/" + inserted.getId())).build();
    }

    @GetMapping
    public List<AdminDetails> getAdmins() {
        return adminService.getAllAdmins();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminDetails> getAdminById(@PathVariable String id) {
        AdminDetails adminDetails = adminService.getAdminById(id);
        if (adminDetails == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(adminDetails);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminDetails> updateAdmin(@RequestBody AdminDetails adminDetails) {
        AdminDetails updated = adminService.updateAdminById(adminDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable String id) {
        adminService.deleteAdminById(id);
        return ResponseEntity.noContent().build();
    }

}
