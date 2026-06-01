package Model.EmploisDeTemps;

import java.time.LocalDateTime;

@FunctionalInterface
public interface Planifiable {
    boolean estDisponible(LocalDateTime debut, LocalDateTime fin);
}