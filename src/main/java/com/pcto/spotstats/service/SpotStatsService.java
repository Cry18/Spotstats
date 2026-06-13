package com.pcto.spotstats.service;

import com.pcto.spotstats.dto.AscoltoRequest;
import com.pcto.spotstats.dto.ProfiloRequest;
import com.pcto.spotstats.dto.SocialRequest;
import com.pcto.spotstats.model.Ascolto;
import com.pcto.spotstats.model.Profilo;
import com.pcto.spotstats.model.Social;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service: contiene la logica di business e lo storage in memoria.
 *
 * Usiamo tre semplici List per accumulare i dati ricevuti dalle API.
 * I dati esistono solo mentre il server è acceso.
 * In un progetto reale, useremmo un database (es. PostgreSQL).
 */
@Service
public class SpotStatsService {

    // -------------------------------------------------------
    // STORAGE IN MEMORIA
    // Tre liste che raccolgono i dati dalle tre API
    // -------------------------------------------------------
    private final List<Ascolto> ascolti = new ArrayList<>();
    private final List<Social>  socials  = new ArrayList<>();
    private final List<Profilo> profili  = new ArrayList<>();

    // -------------------------------------------------------
    // OPERAZIONI SUI DATI DI ASCOLTO
    // -------------------------------------------------------

    public Ascolto aggiungiAscolto(AscoltoRequest request) {
        Ascolto ascolto = new Ascolto(
                request.getBrano(),
                request.getStream(),
                request.getSkipRate(),
                request.getDurataMediaAscolto()
        );
        ascolti.add(ascolto); // aggiunge alla lista in memoria
        return ascolto;
    }

    public List<Ascolto> getTuttiAscolti() {
        return ascolti;
    }

    // -------------------------------------------------------
    // OPERAZIONI SUI DATI SOCIAL
    // -------------------------------------------------------

    public Social aggiungiSocial(SocialRequest request) {
        Social social = new Social(
                request.getBrano(),
                request.getAggiuntePlaylist(),
                request.getCondivisioni(),
                request.getSalvataggi()
        );
        socials.add(social);
        return social;
    }

    public List<Social> getTuttiSocial() {
        return socials;
    }

    // -------------------------------------------------------
    // OPERAZIONI SUI DATI PROFILO
    // -------------------------------------------------------

    public Profilo aggiungiProfilo(ProfiloRequest request) {
        Profilo profilo = new Profilo(
                request.getBrano(),
                request.getArtista(),
                request.getGenere(),
                request.getDurataSecondi()
        );
        profili.add(profilo);
        return profilo;
    }

    public List<Profilo> getTuttiProfili() {
        return profili;
    }
}
