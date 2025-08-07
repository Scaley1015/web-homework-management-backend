package com.example.backend.controller;

import com.example.backend.entity.ClassName;
import com.example.backend.service.ClassNameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/class-name")
public class ClassNameController {
    @Autowired
    private ClassNameService classNameService;
    
    public ClassNameController(ClassNameService classNameService) {
        this.classNameService = classNameService;
    }

    @GetMapping
    public ResponseEntity<List<ClassName>> getAllClassName() {
        return ResponseEntity.ok(classNameService.getAllClassName());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassName> getClassNameById(@PathVariable Long id) {
        return ResponseEntity.ok(classNameService.getClassNameById(id));
    }
    
    @PostMapping
    public ResponseEntity<ClassName> createClassName(@RequestBody ClassName className) {
        return ResponseEntity.ok(classNameService.createClassName(className));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassName> updateClassName(@PathVariable Long id, @RequestBody ClassName className) {
        className.setId(id);
        return ResponseEntity.ok(classNameService.updateClassName(className));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClassName(@PathVariable Long id) {
        classNameService.deleteClassName(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/batch")
    public ResponseEntity<Void> batchDeleteClassName(@RequestBody List<Long> ids) {
        classNameService.batchDeleteClassName(ids);
        return ResponseEntity.noContent().build();
    }
}
