package com.pcto.spotstats.service;

import com.pcto.spotstats.model.Streaming;
import com.pcto.spotstats.repository.StreamingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StreamingService {
    @Autowired
    private StreamingRepository streamingRepository;

    public void aggiungi(Streaming streaming) {
        streamingRepository.salva(streaming);
    }

    public List<Streaming> getAll() {
        return streamingRepository.trovaTutti();
    }
}
