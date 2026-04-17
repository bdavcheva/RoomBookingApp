package mk.finki.ukim.emt.lab.listeners;

import jakarta.transaction.Transactional;
import mk.finki.ukim.emt.lab.events.AccommodationEvent;
import mk.finki.ukim.emt.lab.model.domain.Accommodation;
import mk.finki.ukim.emt.lab.model.domain.Log;
import mk.finki.ukim.emt.lab.repository.LogRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AccommodationEventHandlers {
    private final LogRepository logRepository;

    public AccommodationEventHandlers(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    @EventListener
    @Transactional
    public void onAccommodationEvent(AccommodationEvent event){
        Accommodation accommodation=(Accommodation) event.getSource();
        logRepository.save(new Log(accommodation));
    }
}
