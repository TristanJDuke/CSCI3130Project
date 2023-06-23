package com.csci3130.trellobackend.membership.service.Implementation;

import com.csci3130.trellobackend.membership.model.MembershipModel;
import com.csci3130.trellobackend.membership.repository.Membership_repository;
import com.csci3130.trellobackend.membership.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class MembershipServiceImplementation implements MembershipService {

    @Autowired
    Membership_repository membership_repository;

    public String createMembership(MembershipModel membershipModel){
        membership_repository.save(membershipModel);
        return "Membership data successfully created";
    }


}
