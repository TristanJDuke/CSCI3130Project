package com.csci3130.trellobackend.Membership.entiry;

import com.csci3130.trellobackend.user.entiry.UserModel;

import javax.persistence.*;
import java.util.List;

@Entity
public class MembershipModel {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long Membership_ID;

        private String Membership_Role;



    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "User_ID", referencedColumnName = "id")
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
