package com.pcto.spotstats.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Profilo {
    private String brano;
    private String artista;
    private String genere;
    private int durataSecondi;
}
