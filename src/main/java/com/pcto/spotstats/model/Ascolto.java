package com.pcto.spotstats.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ascolto {
    private String brano;
    private long stream;
    private double skipRate;
    private double durataMediaAscolto;
}
