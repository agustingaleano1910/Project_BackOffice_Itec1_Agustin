package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.TimeSlot;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TimeSlotRepository {

    private final List<TimeSlot> timeSlots = new ArrayList<>();

    public TimeSlotRepository() {
        timeSlots.add(new TimeSlot(1, LocalTime.of(8, 0), LocalTime.of(8, 45)));
        timeSlots.add(new TimeSlot(2, LocalTime.of(8, 45), LocalTime.of(9, 30)));
        timeSlots.add(new TimeSlot(3, LocalTime.of(9, 30), LocalTime.of(10, 15)));
    }

    public void save(TimeSlot timeSlot) {
        timeSlots.add(timeSlot);
    }

    public List<TimeSlot> findAll() {
        return new ArrayList<>(timeSlots);
    }

    public Optional<TimeSlot> findByNumber(Integer number) {
        for (TimeSlot timeSlot : timeSlots) {
            if (timeSlot.getNumber() != null && timeSlot.getNumber().equals(number)) {
                return Optional.of(timeSlot);
            }
        }
        return Optional.empty();
    }
}
