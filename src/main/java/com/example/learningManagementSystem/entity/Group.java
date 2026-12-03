package com.example.learningManagementSystem.entity;

import com.example.learningManagementSystem.service.UpdatableEntity;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "study_groups")
public class Group extends BaseEntity implements UpdatableEntity<Group> {

    @Column(nullable = false)
    private String name;

    @ManyToMany(mappedBy = "groups")
    @JsonIgnore
    private List<Student> students = new ArrayList<>();

    @ManyToMany(mappedBy = "groups")
    @JsonIgnore
    private List<Course> courses = new ArrayList<>();

    public Group() {
    }

    public String getName() {
        return name;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudents(List<Student> studentList) {
        this.students = studentList;
    }

    @Override
    public void updateFrom(Group source) {
        this.name = source.getName();
    }
}