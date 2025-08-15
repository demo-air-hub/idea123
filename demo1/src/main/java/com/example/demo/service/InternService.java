package com.example.demo.service;

import com.example.demo.entity.Intern;
import java.util.List;

public interface InternService {
    boolean addIntern(Intern intern);
    boolean deleteIntern(String tel);
    boolean updateIntern(Intern intern);
    boolean updateName(String tel, String name);
    List<Intern> getAllInterns();
    List<Intern> getByDepartment(Integer department);
    List<Intern> getByMentor(String mentor);
    Intern getByTel(String tel);
}