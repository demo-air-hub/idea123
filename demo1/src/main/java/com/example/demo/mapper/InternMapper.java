package com.example.demo.mapper;

import com.example.demo.entity.Intern;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface InternMapper {

    int insert(Intern intern);
    int deleteById(@Param("tel") String tel);
    int update(Intern intern);
    int updateName(@Param("tel") String tel, @Param("name") String name);
    List<Intern> selectAll();
    Intern selectByTel(@Param("tel") String tel);
    List<Intern> selectByDepartment(@Param("department") Integer department);
    List<Intern> selectByMentor(@Param("mentor") String mentor);
}