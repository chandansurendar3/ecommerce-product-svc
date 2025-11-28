package com.mystore.product.entity;
import jakarta.persistence.*;
@Entity
@Table(name="products")
public class Product {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String description;
  private Double price;
  private Integer stock;
  public Long getId(){return id;} public void setId(Long v){id=v;}
  public String getName(){return name;} public void setName(String v){name=v;}
  public String getDescription(){return description;} public void setDescription(String v){description=v;}
  public Double getPrice(){return price;} public void setPrice(Double v){price=v;}
  public Integer getStock(){return stock;} public void setStock(Integer v){stock=v;}
}
