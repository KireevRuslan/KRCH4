package com.example.learningManagementSystem.entity;

import com.example.learningManagementSystem.service.UpdatableEntity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Student extends BaseEntity implements UpdatableEntity<Student>  {

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;
    @ManyToMany
    @JoinTable(
            name = "student_group",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "group_id")
    )
    private List<Group> groups = new ArrayList<>();
    public Student() {

    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public List<Group> getGroups() {
        return groups;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGroups(List<Group> groupList) {
        this.groups = groupList;
    }

    @Override
    public void updateFrom(Student source) {
        this.firstName = source.getFirstName();
        this.lastName = source.getLastName();
        this.groups = source.getGroups();
    }
}
