package com.example.gestionagencevoyage.entity;

import javax.persistence.*;

@Entity
@Table(name = "employer")
public class EmployerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String username;
    private String password;
    @Enumerated(EnumType.STRING)
    private RoleEnum roleEnum;
    @Enumerated(EnumType.STRING)
    private EtatCompte etat;

    public EmployerEntity() {
    }

    public EmployerEntity(String username, String password, RoleEnum roleEnum, EtatCompte etat) {
        this.username = username;
        this.password = password;
        this.roleEnum = roleEnum;
        this.etat = etat;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public RoleEnum getRoleEnum() {
        return roleEnum;
    }

    public void setRoleEnum(RoleEnum roleEnum) {
        this.roleEnum = roleEnum;
    }

    public EtatCompte getEtat() {
        return etat;
    }

    public void setEtat(EtatCompte etat) {
        this.etat = etat;
    }

    @Override
    public String toString() {
        return "EmployerEntity{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", roleEnum=" + roleEnum +
                ", etat=" + etat +
                '}';
    }
}
