package com.ridehailing.service;

import com.ridehailing.exception.*;
import com.ridehailing.model.common.*;
import com.ridehailing.model.ride.*;
import com.ridehailing.model.user.*;
import com.ridehailing.model.vehicle.VehicleType;
import com.ridehailing.notification.*;
import java.time.LocalDateTime;
import java.util.*;

/** Coordinates ride operations while leaving state invariants inside Ride. */
public final class RideService {
    private final MatchingService matching;
    private final Notifier notifier;
    private final Map<String,Ride> rides = new LinkedHashMap<>();
    public RideService(MatchingService matching, Notifier notifier){this.matching=Objects.requireNonNull(matching);this.notifier=Objects.requireNonNull(notifier);}
    public Ride bookRide(Customer customer, Location pickup, Location destination, VehicleType type,
                         List<Captain> captains, boolean cash, LocalDateTime now, String otp)
                         throws RideHailingException {
        if(pickup.distanceTo(destination)<=0)throw new InvalidBookingException("Pickup and destination must differ");
        Captain captain=matching.nearest(captains,type,pickup,pickup.distanceTo(destination),cash);
        if(captain==null)throw new InvalidBookingException("No eligible captain is available");
        Ride ride=new Ride(customer,pickup,destination,otp,now);
        try { captain.accept(); ride.assign(captain); }
        catch(RuntimeException ex){throw new CaptainBusyException("Captain could not accept the ride: "+ex.getMessage());}
        rides.put(ride.id(),ride); notifier.notify(customer,RideEvent.CAPTAIN_ASSIGNED,"Captain "+captain.name()+" assigned to "+ride.id());
        return ride;
    }
    public Optional<Ride> find(String id){return Optional.ofNullable(rides.get(id));}
    public List<Ride> history(){return List.copyOf(rides.values());}
}
