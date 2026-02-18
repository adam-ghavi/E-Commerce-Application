package com.app.payloads;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankTransferDTO {
  private OrderDTO orderDTO;
  private Map<String, String> bankAccounts;
}
