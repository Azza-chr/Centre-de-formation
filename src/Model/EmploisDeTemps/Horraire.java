package Model.EmploisDeTemps;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record Horraire(LocalDateTime debut, LocalDateTime fin) {
    
    public Horraire {
        if (debut.isAfter(fin)) {
            throw new IllegalArgumentException("La date de début doit être avant la date de fin");
        }
    }

    public long getDureeEnMinutes() {
        return java.time.Duration.between(debut, fin).toMinutes();
    }

    public boolean chevauche(Horraire autre) {
        return !this.fin.isBefore(autre.debut) && !this.debut.isAfter(autre.fin);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return debut.format(formatter) + " - " + fin.format(formatter);
    }
}