package com.rcoem.sms.interfaces;

import com.rcoem.sms.application.dto.TeacherDetails;
import com.rcoem.sms.application.services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
    @Autowired
    TeacherService teacherService;

    @PostMapping
    public ResponseEntity addTeacher(@RequestBody TeacherDetails teacherDetails) {
        TeacherDetails inserted = teacherService.createTeacher(teacherDetails);
        return ResponseEntity.created(URI.create("/teachers/" + inserted.getId())).build();
    }

    @GetMapping
    public List<TeacherDetails> getTeachers() {
        return teacherService.getAllTeachers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherDetails> getTeacherById(@PathVariable String id) {
        TeacherDetails teacherDetails = teacherService.getTeacherById(id);
        if (teacherDetails == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(teacherDetails);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherDetails> updateTeacher(@RequestBody TeacherDetails teacherDetails) {
        TeacherDetails updated = teacherService.updateTeacherById(teacherDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable String id) {
        teacherService.deleteTeacherById(id);
        return ResponseEntity.noContent().build();
    }
}
