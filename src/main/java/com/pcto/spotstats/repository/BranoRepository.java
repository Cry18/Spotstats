package com.pcto.spotstats.repository;

import com.pcto.spotstats.model.Brano;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * Tiene in memoria la lista dei brani.
 * Ogni brano deve essere inserito una sola volta (no duplicati di titolo).
 */
@Repository
public class BranoRepository {

    private final List<Brano> brani = new ArrayList<>();

    public void salva(Brano brano) {
        brani.add(brano);
    }

    public List<Brano> trovaTutti() {
        return brani;
    }
}
