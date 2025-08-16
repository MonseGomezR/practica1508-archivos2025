package meia2025.models;

import java.util.UUID;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(of = "id")
public class VideoGame {
    
    private final UUID id;
    private String titulo;
    private int hoursPlayed;
    private boolean completed;

    public VideoGame(String titulo, int hoursPlayed, boolean completed) {
        this.id = UUID.randomUUID();
        this.titulo = titulo;
        this.hoursPlayed = hoursPlayed;
        this.completed = completed;
    }

    @Override
    public String toString() {
        return this.titulo + " " + this.id + " " + this.completed + " Horas Jugadas: " + this.hoursPlayed;
    }
    


    
}
