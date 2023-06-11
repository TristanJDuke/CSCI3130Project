package com.csci3130.trellobackend.banking.entity;

import com.csci3130.trellobackend.user.entiry.UserModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;

@Entity
@Table(name = "banking_model")
public class BankingModel {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;

		private String accountNumber;

		private String subAccountNumber;

		@JsonIgnore
		@OneToOne(targetEntity = UserModel.class, mappedBy = "bankingModel", cascade = CascadeType.ALL)
		@JoinColumn(name = "usermodel_id", referencedColumnName = "id")
		private UserModel userModel;


		public Long getId() {
				return id;
		}

		public void setId(Long id) {
				this.id = id;
		}

		public String getAccountNumber() {
				return accountNumber;
		}

		public void setAccountNumber(String accountNumber) {
				this.accountNumber = accountNumber;
		}

		public String getSubAccountNumber() {
				return subAccountNumber;
		}

		public void setSubAccountNumber(String subAccountNumber) {
				this.subAccountNumber = subAccountNumber;
		}

		public UserModel getUserModel() {
				return userModel;
		}

		public void setUserModel(UserModel userModel) {
				this.userModel = userModel;
		}
}
