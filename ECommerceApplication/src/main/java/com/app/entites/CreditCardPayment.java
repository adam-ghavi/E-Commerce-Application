package com.app.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class CreditCardPayment extends Payment {

	@Column(length = 100)
	private String cardHolderName;

	@Column(length = 4)
	private String cardLast4;

	private Integer cardExpMonth;

	private Integer cardExpYear;

}
