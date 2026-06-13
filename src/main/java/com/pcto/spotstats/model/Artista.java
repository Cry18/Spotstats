package com.pcto.spotstats.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Rappresenta un artista musicale (dim_artista.csv).
 * Colonne: ArtistaID, NomeArtista, Paese
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Artista {

    private String artistaId;
    private String nomeArtista;
    private String paese;
}
