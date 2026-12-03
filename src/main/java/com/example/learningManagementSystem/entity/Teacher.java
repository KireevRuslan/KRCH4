package com.example.learningManagementSystem.entity;

import com.example.learningManagementSystem.service.UpdatableEntity;
import jakarta.persistence.*;

@Entity
public class Teacher extends BaseEntity implements UpdatableEntity<Teacher> {

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    public Teacher() {

    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public void updateFrom(Teacher source) {
        this.firstName = source.getFirstName();
        this.lastName = source.getLastName();
    }
}
