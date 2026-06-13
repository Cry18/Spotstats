package com.pcto.spotstats.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Rappresenta un brano nella classifica SpotStats.
 * Ogni brano compare UNA SOLA VOLTA — nessuna rilevazione nel tempo.
 *
 * Colonne output (classifica_brani.csv):
 *   DataUscita          – data di pubblicazione del brano (gg/mm/aaaa)
 *   Brano               – titolo del brano (identificatore univoco)
 *   Artista             – nome dell'artista
 *   Streams             – numero totale di stream su Spotify
 *   PosizioneClassifica – posizione attuale in classifica (1 = primo)
 *   Durata              – durata del brano (mm:ss)
 *   Download            – numero totale di download
 *   Like                – numero di like/cuori ricevuti
 *   Saves               – quante volte è stato salvato in una playlist
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Brano {

    private String dataUscita;           // formato: gg/mm/aaaa
    private String brano;                // titolo — deve essere univoco
    private String artista;
    private long streams;
    private int posizioneClassifica;
    private String durata;               // formato: mm:ss  (es. "3:22")
    private long download;
    private long like;
    private long saves;
}
