package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class CustomerReturn {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int customerReturnId;

  private LocalDate returnDate;
  private int quantity;
  private String reason;
  private String product;
  public CustomerReturn() {
   // TODO document why this constructor is empty
  }
  public int getCustomerReturnId() {
    return customerReturnId;
  }
  public void setCustomerReturnId(int customerReturnId) {
    this.customerReturnId = customerReturnId;
  }
  public LocalDate getReturnDate() {
    return returnDate;
  }
  public void setReturnDate(LocalDate returnDate) {
    this.returnDate = returnDate;
  }
  public int getQuantity() {
    return quantity;
  }
  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }
  public String getReason() {
    return reason;
  }
  public void setReason(String reason) {
    this.reason = reason;
  }
  public String getProduct() {
    return product;
  }
  public void setProduct(String product) {
    this.product = product;
  }
   
  


}

