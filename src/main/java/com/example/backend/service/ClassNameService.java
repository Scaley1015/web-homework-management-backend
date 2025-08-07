package com.example.backend.service;

import com.example.backend.entity.ClassName;
import com.example.backend.repository.ClassNameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClassNameService {
    @Autowired
    private ClassNameRepository classNameRepository;
    
    public ClassNameService(ClassNameRepository classNameRepository) {
        this.classNameRepository = classNameRepository;
    }

    public List<ClassName> getAllClassName() {
        return classNameRepository.findAll();
    }

    public ClassName createClassName(ClassName className) {
        return classNameRepository.save(className);
    }

    public ClassName getClassNameById(Long id) {
        return classNameRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("ClassName not found with id: " + id));
    }

    public ClassName updateClassName(ClassName className) {
        return classNameRepository.save(className);
    }

    public void deleteClassName(Long id) {
        ClassName className = getClassNameById(id);
        classNameRepository.delete(className);
    }

    @Transactional
    public void batchDeleteClassName(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("ID列表不能为空");
        }
        classNameRepository.deleteAllByIdInBatch(ids);
    }
}
