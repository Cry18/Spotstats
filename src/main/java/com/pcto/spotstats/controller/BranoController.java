package com.pcto.spotstats.controller;

import com.pcto.spotstats.model.Brano;
import com.pcto.spotstats.service.BranoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * POST /api/brani   → inserisce un brano nella classifica
 * GET  /api/brani   → restituisce tutti i brani inseriti
 */
@RestController
@RequestMapping("/api/brani")
public class BranoController {

    @Autowired
    private BranoService branoService;

    /**
     * Inserisce un brano.
     * Esempio body JSON:
     * {
     *   "dataUscita": "29/03/2019",
     *   "brano": "Blinding Lights",
     *   "artista": "The Weeknd",
     *   "streams": 4200000000,
     *   "posizioneClassifica": 1,
     *   "durata": "3:22",
     *   "download": 18000000,
     *   "like": 9500000,
     *   "saves": 22000000
     * }
     */
    @PostMapping
    public String inserisci(@RequestBody Brano brano) {
        branoService.aggiungi(brano);
        return "Brano \"" + brano.getBrano() + "\" inserito correttamente.";
    }

    @GetMapping
    public List<Brano> getAll() {
        return branoService.getAll();
    }
}
