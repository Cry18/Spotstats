package com.pcto.spotstats.dto;

import lombok.Data;

@Data
public class ProfiloRequest {
    private String brano;
    private String artista;
    private String genere;
    private int durataSecondi;
}
