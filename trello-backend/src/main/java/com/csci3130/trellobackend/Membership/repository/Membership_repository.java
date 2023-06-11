package com.csci3130.trellobackend.Membership.repository;

import com.csci3130.trellobackend.Membership.entiry.MembershipModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Membership_repository extends JpaRepository<MembershipModel, Long> {

    MembershipModel findByMembership_ID(Long Membership_ID);

    MembershipModel findByMembership_Role(String Membership_Role);

}
