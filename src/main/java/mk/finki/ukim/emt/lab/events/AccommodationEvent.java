package mk.finki.ukim.emt.lab.events;

import mk.finki.ukim.emt.lab.model.domain.Accommodation;
import mk.finki.ukim.emt.lab.model.domain.Host;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

public class AccommodationEvent extends ApplicationEvent {
    private LocalDateTime when;

    public AccommodationEvent(Accommodation source) {
        super(source);
        this.when = LocalDateTime.now();
    }

    public AccommodationEvent(Host source, LocalDateTime when) {
        super(source);
        this.when = when;
    }

    public LocalDateTime getWhen() {
        return when;
    }


}
