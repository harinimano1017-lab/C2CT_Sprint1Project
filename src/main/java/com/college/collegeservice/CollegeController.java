package com.college.collegeservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/colleges")
public class CollegeController {

    @Autowired
    private CollegeService service;

    // GET ALL
    @GetMapping
    public List<College> getColleges() {
        return service.getAllColleges();
    }

    // ADD
    @PostMapping
    public College addCollege(@RequestBody College college) {
        return service.saveCollege(college);
    }

    // UPDATE
    @PutMapping("/{id}")
    public College updateCollege(@PathVariable int id,
                                 @RequestBody College college) {
        college.setCollege_id(id);
        return service.saveCollege(college);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteCollege(@PathVariable int id) {
        service.deleteCollege(id);
        return "Deleted Successfully";
    }
}


