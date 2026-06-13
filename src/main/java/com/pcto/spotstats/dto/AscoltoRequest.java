package com.pcto.spotstats.dto;

import lombok.Data;

@Data
public class AscoltoRequest {
    private String brano;
    private long stream;
    private double skipRate;
    private double durataMediaAscolto;
}
