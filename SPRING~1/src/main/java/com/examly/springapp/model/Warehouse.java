package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Warehouse {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long warehouseId;
  
  private String name;
  private String location;
  
  @OneToMany(mappedBy = "warehouse")
  @JsonIgnore
  private List<StockEntry> stockEntries;
  
  @OneToMany(mappedBy = "warehouse")
  @JsonIgnore
  private List<StockMovement> movements;
  
  public Warehouse() {}
  
  public Long getWarehouseId() {
    return warehouseId;
  }
  
  public void setWarehouseId(Long warehouseId) {
    this.warehouseId = warehouseId;
  }
  
  public String getName() {
    return name;
  }
  
  public void setName(String name) {
    this.name = name;
  }
  
  public String getLocation() {
    return location;
  }
  
  public void setLocation(String location) {
    this.location = location;
  }
  
  public List<StockEntry> getStockEntries() {
    return stockEntries;
  }
  
  public void setStockEntries(List<StockEntry> stockEntries) {
    this.stockEntries = stockEntries;
  }
  
  public List<StockMovement> getMovements() {
    return movements;
  }
  
  public void setMovements(List<StockMovement> movements) {
    this.movements = movements;
  }
}

