# KPI estraibili da classifica_brani.csv

Il file `classifica_brani.csv` contiene una riga per ogni brano con le seguenti colonne:

```
DataUscita ; Brano ; Artista ; Streams ; PosizioneClassifica ; Durata ; Download ; Like ; Saves
```

---

## KPI disponibili

### Brano più ascoltato
Riga con il valore più alto nella colonna `Streams`.

### Artista più ascoltato
Somma della colonna `Streams` raggruppata per `Artista` → prendi il massimo.

### Brano più scaricato
Riga con il valore più alto nella colonna `Download`.

### Brano più salvato in playlist
Riga con il valore più alto nella colonna `Saves`.

### Brano più apprezzato
Riga con il valore più alto nella colonna `Like`.

### Brano più lungo
Converti `Durata` (formato mm:ss) in secondi → prendi il valore massimo.

### Brano più corto
Converti `Durata` (formato mm:ss) in secondi → prendi il valore minimo.

### Artista con più brani in classifica
Conteggio righe raggruppato per `Artista`.

### Top N brani
Ordina tutte le righe per `Streams` in modo decrescente → prendi i primi N.

### Distribuzione per anno di uscita
Estrai l'anno da `DataUscita` (ultimi 4 caratteri del formato gg/mm/aaaa) → raggruppa e conta.

### Engagement rate
Formula per riga: `(Like + Saves) / Streams`
Indica quanto gli utenti interagiscono attivamente rispetto al numero di ascolti.

### Rapporto download / streams
Formula per riga: `Download / Streams`
Indica la percentuale di utenti che sceglie di scaricare il brano rispetto a chi lo ascolta in streaming.
