package com.rcoem.sms.interfaces;

import com.rcoem.sms.application.dto.CourseDetails;
import com.rcoem.sms.application.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    CourseService courseService;

    @PostMapping
    public ResponseEntity addCourse(@RequestBody CourseDetails courseDetails) {
        CourseDetails inserted = courseService.createCourse(courseDetails);
        return ResponseEntity.created(URI.create("/courses/" + inserted.getId())).build();
    }

    @GetMapping
    public List<CourseDetails> getCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDetails> getCourseById(@PathVariable String id) {
        CourseDetails courseDetails = courseService.getCourseById(id);
        if (courseDetails == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(courseDetails);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDetails> updateCourse(
            @PathVariable String id,
            @RequestBody CourseDetails courseDetails) {
        courseDetails.setId(id); // enforce the ID from URL
        CourseDetails updated = courseService.updateCourseById(courseDetails);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable String id) {
        courseService.deleteCourseById(id);
        return ResponseEntity.noContent().build();
    }


}
