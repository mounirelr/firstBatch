package com.first.firstbatch.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
@Entity
@AllArgsConstructor @NoArgsConstructor @Getter
@Setter @ToString
public class Transaction {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long accountId;
    private Date  date;

    @Transient
    private String strDate;

    private Type type;
    private Double amount;
}
