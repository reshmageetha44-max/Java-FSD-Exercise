package com.ridehailing.check;
import com.ridehailing.model.common.*;import com.ridehailing.model.vehicle.*;import com.ridehailing.model.ride.*;import com.ridehailing.service.*;import com.ridehailing.model.payment.*;import com.ridehailing.model.user.*;import com.ridehailing.notification.*;import java.util.*;
public final class SelfCheck {
 private static int pass,fail;private static void check(String n,boolean ok){if(ok)pass++;else fail++;System.out.println((ok?"PASS":"FAIL")+" | "+n);}
 public static void run(){System.out.println("\n========== SELF CHECK ==========");
 check("Money HALF_UP",Money.of("10.005").equals(Money.of("10.01")));
 boolean neg=false;try{Money.of(10).minus(Money.of(20));}catch(IllegalArgumentException e){neg=true;}check("Negative money rejected",neg);
 boolean plate=false;try{new Bike("KA-01-AB-1234","Splendor");}catch(IllegalArgumentException e){plate=true;}check("Non-TN number plate rejected",plate);
 check("Bike minimum fare",new Bike("TN-09-AB-1234","Bike").calculateBaseFare(1,3).equals(Money.of(25)));
 FareService fs=new FareService();CabEconomy ce=new CabEconomy("TN-09-AB-1111","Sedan");
 check("Worked Example 1",fs.receipt(ce,10,25,1,0,false,false,Money.ZERO).total().equals(Money.of("238.88")));
 check("Worked Example 2",fs.receipt(new Auto("TN-09-AB-2222","Auto"),8,20,1.2,6,true,true,Money.of(25)).total().equals(Money.of("178.00")));
 check("Peak hotspot surge",fs.surge(4,true,true,5,2).equals(Money.of("1.8")));
 check("Zero supply surge",fs.surge(4,false,false,2,0).equals(Money.of("1.5")));
 check("Vehicle seat count",new Auto("TN-09-AB-3333","Auto").seatCapacity()==3);
 check("Vehicle type label",VehicleType.CAB_PREMIUM.label().equals("Cab Premium"));
 check("Haversine distance positive",LocationDistance());
 check("Money equality by value",Money.of(20).equals(Money.of("20.00")));
 check("Money hash equality",Money.of(20).hashCode()==Money.of("20.00").hashCode());
 check("Money plus",Money.of(10).plus(Money.of(5)).equals(Money.of(15)));
 check("Money percent",Money.of(200).percent(5).equals(Money.of(10)));
 check("Fare minimum premium",new CabPremium("TN-09-AB-4444","Premium").calculateBaseFare(0,0).equals(Money.of(150)));
 check("Peak travel slower",new Auto("TN-09-AB-5555","Auto").travelMinutes(10,true,false)>=new Auto("TN-09-AB-6666","Auto").travelMinutes(10,false,false));
 check("Congestion travel slower",new Auto("TN-09-AB-7777","Auto").travelMinutes(10,true,true)>new Auto("TN-09-AB-8888","Auto").travelMinutes(10,true,false));
 Customer c=new Customer("Test Customer","+91 98401 23456",com.ridehailing.model.common.ChennaiPlaces.EGMORE,"test@upi");
 c.topUpWallet(Money.of(50));check("Wallet top-up",c.walletBalance().equals(Money.of(50)));
 c.debitWallet(Money.of(20));check("Wallet debit",c.walletBalance().equals(Money.of(30)));
 boolean insufficient=false;try{c.debitWallet(Money.of(100));}catch(IllegalStateException e){insufficient=true;}check("Insufficient wallet rejected",insufficient);
 check("Customer role",c.getRole().equals("Customer"));
 check("Captain id prefix",new Captain("Test Captain","+91 98401 23456",ChennaiPlaces.EGMORE,new Bike("TN-09-AB-9991","Bike")).id().startsWith("CAP-"));
 check("SMS ignores ride started",!new SmsNotifier().handles(RideEvent.RIDE_STARTED));
 check("SMS handles completed",new SmsNotifier().handles(RideEvent.RIDE_COMPLETED));
 check("Ride active status",RideStatus.IN_PROGRESS.active());
 check("Completed ride inactive",!RideStatus.COMPLETED.active());
 check("Cancellation not allowed in progress",!RideStatus.IN_PROGRESS.canBeCancelled());
 check("Cancellation allowed while assigned",RideStatus.CAPTAIN_ASSIGNED.canBeCancelled());
 
 check("Ride cannot start before OTP", rideStartRequiresOtp());
 check("Ride accepts correct OTP", rideOtpWorks());
 check("Ride destination can change once", destinationChangesOnce());
 check("Ride timeline is immutable", timelineImmutable());
 check("Ride third wrong OTP cancels", thirdOtpCancels());
 check("Earnings ledger starts balanced", new EarningsService().isBalanced());
 System.out.println("SELF CHECK RESULT: "+pass+" PASS, "+fail+" FAIL (35 checks)");
 }
 private static com.ridehailing.model.ride.Ride sampleRide(){return new com.ridehailing.model.ride.Ride(new Customer("Lifecycle Test","+91 98401 11111",ChennaiPlaces.EGMORE,"life@upi"),ChennaiPlaces.EGMORE,ChennaiPlaces.TAMBARAM,"1234",java.time.LocalDateTime.of(2026,12,11,9,0));}
 private static boolean rideStartRequiresOtp(){try{var r=sampleRide();r.assign(new Captain("Life Captain","+91 98401 22222",ChennaiPlaces.EGMORE,new Bike("TN-01-AA-1000","Bike")));r.captainArrived();try{r.start();return false;}catch(com.ridehailing.exception.InvalidRideStatusException expected){return true;}}catch(Exception e){return false;}}
 private static boolean rideOtpWorks(){try{var r=sampleRide();r.assign(new Captain("Life Captain","+91 98401 22222",ChennaiPlaces.EGMORE,new Bike("TN-01-AA-1001","Bike")));r.captainArrived();return r.verifyOtp("1234");}catch(Exception e){return false;}}
 private static boolean destinationChangesOnce(){try{var r=sampleRide();r.assign(new Captain("Life Captain","+91 98401 22222",ChennaiPlaces.EGMORE,new Bike("TN-01-AA-1002","Bike")));r.captainArrived();r.verifyOtp("1234");r.start();r.changeDestination(ChennaiPlaces.AIRPORT);try{r.changeDestination(ChennaiPlaces.T_NAGAR);return false;}catch(IllegalStateException expected){return true;}}catch(Exception e){return false;}}
 private static boolean timelineImmutable(){try{var r=sampleRide();r.timeline().add("bad");return false;}catch(UnsupportedOperationException expected){return true;}}
 private static boolean thirdOtpCancels(){try{var r=sampleRide();r.assign(new Captain("Life Captain","+91 98401 22222",ChennaiPlaces.EGMORE,new Bike("TN-01-AA-1003","Bike")));r.captainArrived();r.verifyOtp("0000");r.verifyOtp("0000");r.verifyOtp("0000");return r.status()==RideStatus.CANCELLED;}catch(Exception e){return false;}}
 private static boolean LocationDistance(){return ChennaiPlaces.EGMORE.distanceTo(ChennaiPlaces.TAMBARAM)>10;}
}
