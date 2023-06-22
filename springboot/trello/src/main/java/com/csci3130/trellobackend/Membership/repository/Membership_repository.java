package com.csci3130.trellobackend.Membership.repository;

import com.csci3130.trellobackend.Membership.entiry.MembershipModel;
import com.csci3130.trellobackend.user.entiry.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Membership_repository extends JpaRepository<MembershipModel, Long> {
    MembershipModel findBymembershipID(Long membershipID);
}
