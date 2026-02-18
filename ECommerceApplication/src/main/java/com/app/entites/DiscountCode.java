package com.app.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "discount_code")
@NoArgsConstructor
@AllArgsConstructor
public class DiscountCode {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long discounID;

  @NotBlank
  private Double discountPercentage;

  @NotBlank
  private String promoCode;
}
