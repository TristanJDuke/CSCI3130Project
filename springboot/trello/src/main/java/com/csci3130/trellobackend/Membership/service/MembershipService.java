package com.csci3130.trellobackend.Membership.service;

import com.csci3130.trellobackend.Membership.entiry.MembershipModel;
import com.csci3130.trellobackend.Membership.repository.Membership_repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class MembershipService implements IMembershipService {

    @Autowired
    Membership_repository membership_repository;

    public String createMembership(MembershipModel membershipModel){
        membership_repository.save(membershipModel);
        return "Membership data successfully created";
    }


}
