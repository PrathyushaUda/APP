package com.springbootframe.App3.StudentRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springbootframe.App3.model.StudentInfo;

public interface StudentRepository extends JpaRepository<StudentInfo, Integer> {

}
