package com.pcto.spotstats.repository;

import com.pcto.spotstats.model.Streaming;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StreamingRepository {
    private final List<Streaming> streamings = new ArrayList<>();
    public void salva(Streaming streaming) { streamings.add(streaming); }
    public List<Streaming> trovaTutti() { return streamings; }
}
