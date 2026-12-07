package workshop;

import workshop.event.*;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Workshop {
    private final Clock clock;
    private final List<WorkshopEvent> events = new ArrayList<>();

    public Workshop() {
        this(Clock.systemUTC());
    }

    public Workshop(Clock clock) {
        this.clock = clock;
    }

    public void login(String elf) {
        events.add(new LoginEvent(now(), elf));
    }

    public void logout(String elf) {
        events.add(new LogoutEvent(now(), elf));
    }

    public void assemble(String elf, int quantity, String toy) {
        events.add(new AssemblyEvent(now(), elf, quantity, toy));
    }

    public void packageToys(String elf, int quantity, String toy) {
        events.add(new PackagingEvent(now(), elf, quantity, toy));
    }

    public void repair(String elf, String object) {
        events.add(new RepairEvent(now(), elf, object));
    }

    public List<WorkshopEvent> events() {
        return Collections.unmodifiableList(events);
    }

    private LocalDateTime now() {
        return LocalDateTime.now(clock);
    }
}
