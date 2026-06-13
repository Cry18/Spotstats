package com.pcto.spotstats.service;

import com.pcto.spotstats.model.Brano;
import com.pcto.spotstats.repository.BranoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Genera il file di output per Power BI:
 *
 *   classifica_brani.csv
 *   Colonne: DataUscita, Brano, Artista, Streams, PosizioneClassifica,
 *            Durata, Download, Like, Saves
 */
@Service
public class CsvExportService {

    @Autowired
    private BranoRepository branoRepository;

    public byte[] generaClassificaBrani() {

        List<Brano> brani = branoRepository.trovaTutti();

        StringBuilder csv = new StringBuilder();

        // Intestazione colonne
        csv.append("DataUscita;Brano;Artista;Streams;PosizioneClassifica;Durata;Download;Like;Saves\n");

        // Una riga per ogni brano
        for (Brano b : brani) {
            csv.append(b.getDataUscita()).append(";")
               .append(b.getBrano()).append(";")
               .append(b.getArtista()).append(";")
               .append(b.getStreams()).append(";")
               .append(b.getPosizioneClassifica()).append(";")
               .append(b.getDurata()).append(";")
               .append(b.getDownload()).append(";")
               .append(b.getLike()).append(";")
               .append(b.getSaves())
               .append("\n");
        }

        return csv.toString().getBytes();
    }
}
