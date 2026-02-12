package com.mvc.pinky.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class item {


   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int itemID;
   private String itemNameARabic;
   private String itemNameGerman;
   private double quantityInRest;
   private double quantityInventory;
   private double unitAmount;
   private double totalAmount;
   private double unitPrice;
   private double totalPrice;
   private String vendor;




}
