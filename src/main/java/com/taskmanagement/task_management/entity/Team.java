package com.taskmanagement.task_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "teams")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private BigInteger id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description",length = 255)
    private String description;

    @ManyToMany
    @JoinTable(name = "user_teams",joinColumns = @JoinColumn(name = "team_id"),
    inverseJoinColumns = @JoinColumn(name = "user_id"))
    private Set<User> users=new HashSet<>();

    @ManyToMany(mappedBy = "teams")
    private Set<Project> projects=new HashSet<>();
}
