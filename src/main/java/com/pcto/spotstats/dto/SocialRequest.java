package com.pcto.spotstats.dto;

import lombok.Data;

@Data
public class SocialRequest {
    private String brano;
    private int aggiuntePlaylist;
    private int condivisioni;
    private int salvataggi;
}
