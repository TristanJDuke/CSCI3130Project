package com.csci3130.trellobackend.Membership.entiry;

import com.csci3130.trellobackend.user.entiry.UserModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class MembershipModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Membership_ID")
    private Long Membership_ID;

    @Column(name = "Membership_Role")
    private String Membership_Role;



    @OneToMany(targetEntity = UserModel.class,cascade = CascadeType.ALL)
    @JoinColumn(name = "assign_membership_id", referencedColumnName = "membership_id")
    List<UserModel> Users;


    //all args constructor
    public MembershipModel(Long membership_ID, String membership_Role, Long user_ID) {
        Membership_ID = membership_ID;
        Membership_Role = membership_Role;
    }


    //no arg constructor

    public MembershipModel() {
    }




    //Getter and Setter

    public List<UserModel> getUsers() {
        return Users;
    }

    public void setUsers(List<UserModel> users) {
        Users = users;
    }

    public Long getMembership_ID() {
        return Membership_ID;
    }

    public void setMembership_ID(Long membership_ID) {
        Membership_ID = membership_ID;
    }

    public String getMembership_Role() {
        return Membership_Role;
    }

    public void setMembership_Role(String membership_Role) {
        Membership_Role = membership_Role;
    }

}
