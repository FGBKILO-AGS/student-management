package com.zby.demo.entity;

import lombok.Data;

import java.util.List;

/**
 * @Author ChrisPhantom
 * @CreateDate 2020/12/21 11:18
 */

@Data
public class StudentSelectCourses {

    private Student student;
    private List<Course> studentSelectCourses;

}
