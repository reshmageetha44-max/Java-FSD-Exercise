package com.ridehailing.model.ride;

import com.ridehailing.exception.InvalidRideStatusException;
import com.ridehailing.model.common.Location;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.user.Captain;
import java.time.LocalDateTime;
import java.util.*;

/** Aggregate root: all legal status changes are guarded by domain methods. */
public final class Ride {
    private static long sequence = 5000;
    private final String id = "RIDE-" + (++sequence);
    private final Customer customer;
    private Captain captain;
    private final Location pickup;
    private Location destination;
    private Location current;
    private RideStatus status = RideStatus.REQUESTED;
    private final String otp;
    private int wrongOtpAttempts;
    private boolean otpVerified;
    private boolean destinationChanged;
    private final List<String> timeline = new ArrayList<>();
    private final LocalDateTime createdAt;

    public Ride(Customer customer, Location pickup, Location destination, String otp, LocalDateTime createdAt) {
        this.customer=Objects.requireNonNull(customer); this.pickup=Objects.requireNonNull(pickup);
        this.destination=Objects.requireNonNull(destination); this.current=pickup;
        if (otp == null || !otp.matches("\\d{4}")) throw new IllegalArgumentException("OTP must be four digits");
        this.otp=otp; this.createdAt=Objects.requireNonNull(createdAt); add("REQUESTED");
    }
    private void require(RideStatus expected) throws InvalidRideStatusException {
        if(status!=expected) throw new InvalidRideStatusException("Expected "+expected+" but ride is "+status);
    }
    private void add(String event) { timeline.add(createdAt+" | "+event); }
    public void assign(Captain c) throws InvalidRideStatusException { require(RideStatus.REQUESTED); captain=Objects.requireNonNull(c); status=RideStatus.CAPTAIN_ASSIGNED; add("CAPTAIN_ASSIGNED: "+c.name()); }
    public void captainArrived() throws InvalidRideStatusException { require(RideStatus.CAPTAIN_ASSIGNED); status=RideStatus.CAPTAIN_ARRIVED; add("CAPTAIN_ARRIVED"); }
    public boolean verifyOtp(String entered) throws InvalidRideStatusException {
        require(RideStatus.CAPTAIN_ARRIVED);
        if(otp.equals(entered)){otpVerified=true;add("OTP_VERIFIED");return true;}
        wrongOtpAttempts++; add("WRONG_OTP_ATTEMPT_"+wrongOtpAttempts);
        if(wrongOtpAttempts>=3){status=RideStatus.CANCELLED;add("CANCELLED: OTP_FAILED (no fee)");}
        return false;
    }
    public void start() throws InvalidRideStatusException { require(RideStatus.CAPTAIN_ARRIVED); if(!otpVerified) throw new InvalidRideStatusException("A valid OTP is required before starting"); status=RideStatus.IN_PROGRESS; add("IN_PROGRESS"); }
    public void moveTo(Location at){if(status!=RideStatus.IN_PROGRESS)throw new IllegalStateException("Ride is not in progress");current=Objects.requireNonNull(at);}
    public void changeDestination(Location next) throws InvalidRideStatusException { require(RideStatus.IN_PROGRESS); if(destinationChanged)throw new IllegalStateException("Destination can only be changed once");destination=Objects.requireNonNull(next);destinationChanged=true;add("DESTINATION_CHANGED: "+next); }
    public void complete() throws InvalidRideStatusException { require(RideStatus.IN_PROGRESS);current=destination;status=RideStatus.COMPLETED;add("COMPLETED"); }
    public void endEarly(Location at) throws InvalidRideStatusException { require(RideStatus.IN_PROGRESS);current=Objects.requireNonNull(at);destination=at;status=RideStatus.COMPLETED;add("ENDED_EARLY: "+at); }
    public void cancel(CancellationReason reason) throws InvalidRideStatusException { if(!status.canBeCancelled())throw new InvalidRideStatusException("Cannot cancel ride in "+status);status=RideStatus.CANCELLED;add("CANCELLED: "+reason); }
    public String id(){return id;} public Customer customer(){return customer;} public Captain captain(){return captain;}
    public Location pickup(){return pickup;} public Location destination(){return destination;} public Location current(){return current;}
    public RideStatus status(){return status;} public int wrongOtpAttempts(){return wrongOtpAttempts;}
    public boolean destinationChanged(){return destinationChanged;} public LocalDateTime createdAt(){return createdAt;}
    public List<String> timeline(){return Collections.unmodifiableList(timeline);}
    @Override public boolean equals(Object o){return o instanceof Ride r && id.equals(r.id);}
    @Override public int hashCode(){return id.hashCode();}
    @Override public String toString(){return id+" "+status+" "+pickup+" -> "+destination;}
}
