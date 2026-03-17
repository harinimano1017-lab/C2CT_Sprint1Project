package com.college.collegeservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CollegeService {

    @Autowired
    private CollegeRepository repository;

    public List<College> getAllColleges() {
        return repository.findAll();
    }

    public College saveCollege(College college) {
        return repository.save(college);
    }

    public void deleteCollege(int id) {
        repository.deleteById(id);
    }
}