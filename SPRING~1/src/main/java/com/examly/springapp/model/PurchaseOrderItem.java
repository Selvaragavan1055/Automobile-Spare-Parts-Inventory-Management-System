package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.*;

@Entity
public class PurchaseOrderItem {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int purchaseOrderItemId;

  private int quantity;
  private int unitPrice;
  private int purchaseOrder;
  private String product;


  public PurchaseOrderItem() {
  }


  public int getPurchaseOrderItemId() {
    return purchaseOrderItemId;
  }


  public void setPurchaseOrderItemId(int purchaseOrderItemId) {
    this.purchaseOrderItemId = purchaseOrderItemId;
  }


  public int getQuantity() {
    return quantity;
  }


  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }


  public int getUnitPrice() {
    return unitPrice;
  }


  public void setUnitPrice(int unitPrice) {
    this.unitPrice = unitPrice;
  }


  public int getPurchaseOrder() {
    return purchaseOrder;
  }


  public void setPurchaseOrder(int purchaseOrder) {
    this.purchaseOrder = purchaseOrder;
  }


  public String getProduct() {
    return product;
  }


  public void setProduct(String product) {
    this.product = product;
  }
  
   
  

  
}

