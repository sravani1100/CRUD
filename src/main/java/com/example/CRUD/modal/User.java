package com.example.CRUD.modal;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class User extends BaseModal{

    private String name;
    private String phoneNumber;
    private String gender;

}
