package com.pcto.spotstats.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Rappresenta un record di streaming (fact_streaming.xlsx).
 * Colonne: AscoltoID, Data, BranoID, ArtistaID, Streams, Posizione
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Streaming {

    private int ascoltoId;
    private String data;       // formato: YYYY-MM-DD
    private String branoId;
    private String artistaId;
    private int streams;
    private int posizione;     // posizione in classifica (1 = primo)
}
