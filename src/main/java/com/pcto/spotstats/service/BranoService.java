package com.pcto.spotstats.service;

import com.pcto.spotstats.model.Brano;
import com.pcto.spotstats.repository.BranoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranoService {

    @Autowired
    private BranoRepository branoRepository;

    public void aggiungi(Brano brano) {
        branoRepository.salva(brano);
    }

    public List<Brano> getAll() {
        return branoRepository.trovaTutti();
    }
}
