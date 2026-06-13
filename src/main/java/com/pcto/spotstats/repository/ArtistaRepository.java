package com.pcto.spotstats.repository;

import com.pcto.spotstats.model.Artista;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ArtistaRepository {
    private final List<Artista> artisti = new ArrayList<>();
    public void salva(Artista artista) { artisti.add(artista); }
    public List<Artista> trovaTutti() { return artisti; }
}
