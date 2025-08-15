package com.example.demo.controller;

import com.example.demo.entity.Intern;
import com.example.demo.service.InternService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api")
public class InternController {

    private final InternService internService;
    @Autowired
    public InternController(InternService internService) {
        this.internService = internService;
    }
    @PostMapping("/add")
    public boolean addIntern(@RequestBody Intern intern) {

        return internService.addIntern(intern);
    }

    @GetMapping("/get/all")
    public List<Intern> getAllInterns() {
        return internService.getAllInterns();
    }
    @GetMapping("/department/{deptId}")
    public List<Intern> getByDepartment(@PathVariable Integer deptId) {
        return internService.getByDepartment(deptId);
    }
    @PostMapping("/del")
    public boolean deleteIntern(@RequestParam String tel) {
        return internService.deleteIntern(tel);
    }
    @PostMapping("/mod/lazy")
    public boolean updateIntern(@RequestBody Intern intern) {
        return internService.updateIntern(intern);
    }

    @PostMapping("/mod/name")
    public boolean updateName(@RequestParam String tel, // 改为 String
                              @RequestParam String name) {
        return internService.updateName(tel, name);
    }
    @GetMapping("/get/tel/{tel}")
    public Intern getByTel(@PathVariable String tel) {
        return internService.getByTel(tel);
    }
}