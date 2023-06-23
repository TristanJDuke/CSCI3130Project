package com.csci3130.trellobackend.membership.controller;

import com.csci3130.trellobackend.membership.model.MembershipModel;
import com.csci3130.trellobackend.membership.service.Implementation.MembershipServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/membership")
public class MembershipController {

    @Autowired
    MembershipServiceImplementation membershipService;


    @PostMapping("/save")
    public String createMembership(@RequestBody MembershipModel membershipModel){
        String response = membershipService.createMembership(membershipModel);
        return response;
    }


    //Update

    //getall

}
