package com.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.entites.DiscountCode;

@Repository
public interface DiscountCodeRepo extends JpaRepository<DiscountCode, Long> {
  @Query("SELECT dc FROM DiscountCode dc WHERE dc.promoCode = ?1")
  DiscountCode findDiscountCodeByPromoCode(String promoCode);
}
