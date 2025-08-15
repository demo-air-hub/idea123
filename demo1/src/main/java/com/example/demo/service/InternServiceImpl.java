package com.example.demo.service;

import com.example.demo.entity.Intern;
import com.example.demo.mapper.InternMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InternServiceImpl implements InternService {

    private final InternMapper internMapper;

    @Autowired
    public InternServiceImpl(InternMapper internMapper) {
        this.internMapper = internMapper;
    }

    @Override
    public boolean addIntern(Intern intern) {
        return internMapper.insert(intern) > 0;
    }

    @Override
    public boolean deleteIntern(String tel) {
        return internMapper.deleteById(tel) > 0;
    }

    @Override
    public boolean updateIntern(Intern intern) {
        return internMapper.update(intern) > 0;
    }

    @Override
    public boolean updateName(String tel, String name) {
        return internMapper.updateName(tel, name) > 0;
    }

    @Override
    public List<Intern> getAllInterns() {
        return internMapper.selectAll();
    }

    @Override
    public List<Intern> getByDepartment(Integer department) {
        return internMapper.selectByDepartment(department);
    }

    @Override
    public List<Intern> getByMentor(String mentor) {
        return internMapper.selectByMentor(mentor);
    }

    @Override
    public Intern getByTel(String tel) {
        return internMapper.selectByTel(tel);
    }
}