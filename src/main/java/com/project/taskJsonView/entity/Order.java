package com.project.taskJsonView.entity;

import com.fasterxml.jackson.annotation.JsonView;
import com.project.taskJsonView.view.Views;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonView(Views.UserDetails.class)
    private Integer id;

    @Column(name = "name")
    @JsonView(Views.UserDetails.class)
    @NotBlank(message = "The field name must be filled in")
    private String name;

    @Column(name = "price")
    @JsonView(Views.UserDetails.class)
    @NotBlank(message = "The field price must be filled in")
    @Min(value = 1,message = "Min value must be 1")
    private Integer price;

    @Column(name = "amount")
    @JsonView(Views.UserDetails.class)
    @NotBlank(message = "The field amount must be filled in")
    @Min(value = 1,message = "Min value must be 1")
    private Integer amount;

    @Column(name = "status")
    @JsonView(Views.UserDetails.class)
    @NotBlank(message = "The field status must be filled in")
    private String status;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;
}
