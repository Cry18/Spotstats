package com.pcto.spotstats.service;

import com.pcto.spotstats.model.Artista;
import com.pcto.spotstats.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ArtistaService {
    @Autowired
    private ArtistaRepository artistaRepository;

    public void aggiungi(Artista artista) {
        artistaRepository.salva(artista);
    }

    public List<Artista> getAll() {
        return artistaRepository.trovaTutti();
    }
}
