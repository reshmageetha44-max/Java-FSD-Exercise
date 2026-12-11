package com.ridehailing.service;
import com.ridehailing.model.user.Captain;import com.ridehailing.model.common.Location;import com.ridehailing.model.vehicle.VehicleType;import java.util.*;
public final class MatchingService {
 public Captain nearest(List<Captain> captains,VehicleType type,Location pickup,double tripKm,boolean cash){return captains.stream().filter(Captain::available).filter(c->c.vehicle().getType()==type).filter(c->c.location().distanceTo(pickup)<=7.5).filter(c->tripKm<=c.maxTripKm()).filter(c->!cash||c.dues().compareTo(com.ridehailing.model.common.Money.of(500))<=0).min(Comparator.comparingDouble((Captain c)->c.location().distanceTo(pickup)).thenComparing(Captain::id)).orElse(null);}
}
