package com.ridehailing.time;
import java.time.LocalDateTime;
public final class SimulatedClock {private LocalDateTime now;public SimulatedClock(LocalDateTime start){now=start;}public LocalDateTime now(){return now;}public void advanceMinutes(long n){now=now.plusMinutes(n);}public void set(LocalDateTime t){if(t.isBefore(now))throw new IllegalArgumentException("Clock cannot move backwards");now=t;}}
