package com.pcto.spotstats.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Social {
    private String brano;
    private int aggiuntePlaylist;
    private int condivisioni;
    private int salvataggi;
}
