package com.csci3130.trellobackend.membership.repository;

import com.csci3130.trellobackend.membership.model.MembershipModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Membership_repository extends JpaRepository<MembershipModel, Long> {
    MembershipModel findBymembershipID(Long membershipID);
}
