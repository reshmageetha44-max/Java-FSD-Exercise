package com.ridehailing.notification;
import com.ridehailing.model.user.User;
import java.util.Set;
public final class SmsNotifier implements Notifier {private static final Set<RideEvent> IMPORTANT=Set.of(RideEvent.CAPTAIN_ASSIGNED,RideEvent.RIDE_COMPLETED,RideEvent.PAYMENT_SUCCESS,RideEvent.PAYMENT_FAILED,RideEvent.RIDE_CANCELLED);public boolean handles(RideEvent e){return IMPORTANT.contains(e);}public void notify(User u,RideEvent e,String m){System.out.println("[SMS to "+u.name()+"] "+m);}}
