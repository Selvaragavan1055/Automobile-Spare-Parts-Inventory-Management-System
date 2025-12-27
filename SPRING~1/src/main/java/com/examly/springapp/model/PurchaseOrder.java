package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
public class PurchaseOrder {
  
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private int purchaseOrderId;

  private int orderNumber;
  private LocalDate orderDate;
  private String status;
  private int supplier;

  public PurchaseOrder() {
  }
   
  public int getPurchaseOrderId() {
  return purchaseOrderId;
  }

  public void setPurchaseOrderId(int purchaseOrderId) {
  this.purchaseOrderId = purchaseOrderId;
  }

  public int getOrderNumber() {
  return orderNumber;
  }

  public void setOrderNumber(int orderNumber) {
  this.orderNumber = orderNumber;
  }

  public LocalDate getOrderDate() {
  return orderDate;
  }

  public void setOrderDate(LocalDate orderDate) {
  this.orderDate = orderDate;
  }

  public String getStatus() {
  return status;
  }

  public void setStatus(String status) {
  this.status = status;
  }

  public int getSupplier() {
  return supplier;
  }

  public void setSupplier(int supplier) {
  this.supplier = supplier;
  }

  

  

}
