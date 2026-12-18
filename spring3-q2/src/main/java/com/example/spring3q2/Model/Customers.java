package com.example.spring3q2.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Customers {
    private String ID;
    private String Username;
    private double Balance;
}
