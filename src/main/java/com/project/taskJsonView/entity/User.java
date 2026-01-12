package com.project.taskJsonView.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.project.taskJsonView.view.Views;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonView(Views.UserSummary.class)
    private Integer id;
    @Column(name = "name")
    @JsonView(Views.UserSummary.class)
    @NotBlank(message = "The field name must be filled in")
    private String name;
    @Column(name = "surname")
    @JsonView(Views.UserSummary.class)
    @NotBlank(message = "The field surname must be filled in")
    private String surname;
    @Column(name = "email")
    @JsonView(Views.UserSummary.class)
    @Email
    @NotBlank(message = "The field email must be filled in")
    private String email;

    @OneToMany(cascade = CascadeType.ALL,
            mappedBy = "user")
    @JsonView(Views.UserDetails.class)
    private List<Order> orders;

}
