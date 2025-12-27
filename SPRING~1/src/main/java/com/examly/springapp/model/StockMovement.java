package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class StockMovement {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long movementId;
  
  private Integer quantity;
  private String movementType;
  
  @ManyToOne
  @JoinColumn(name = "product_id")
  private Product product;
  
  @ManyToOne
  @JoinColumn(name = "warehouse_id")
  private Warehouse warehouse;
  
  public StockMovement() {}
  
  public Long getMovementId() {
    return movementId;
  }
  
  public void setMovementId(Long movementId) {
    this.movementId = movementId;
  }
  
  public Integer getQuantity() {
    return quantity;
  }
  
  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }
  
  public String getMovementType() {
    return movementType;
  }
  
  public void setMovementType(String movementType) {
    this.movementType = movementType;
  }
  
  public Product getProduct() {
    return product;
  }
  
  public void setProduct(Product product) {
    this.product = product;
  }
  
  public Warehouse getWarehouse() {
    return warehouse;
  }
  
  public void setWarehouse(Warehouse warehouse) {
    this.warehouse = warehouse;
  }
}

