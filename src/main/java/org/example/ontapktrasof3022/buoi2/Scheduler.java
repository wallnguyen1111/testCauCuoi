package org.example.ontapktrasof3022.buoi2;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.*;
import java.time.format.DateTimeFormatter;

@Component
public class Scheduler {
    private final Instant startTime = Instant.now();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    @Scheduled(fixedRate = 10000)
    public void getCurrentTime() {
        Instant now = Instant.now();
        LocalTime currentTime = LocalTime.now(ZoneId.of("Asia/Ho_Chi_Minh"));
        System.out.println("Gio hien tai" + currentTime);

        Duration upTime = Duration.between(startTime, now);
        long hours = upTime.toHours();
        long minutes = upTime.toMinutesPart();
        long seconds = upTime.toSecondsPart();
        System.out.printf("Ung dung chat duoc %02d, %02d, %02d%n", hours, minutes, seconds);
    }
}
