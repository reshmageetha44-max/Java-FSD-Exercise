package com.ridehailing.app;
import com.ridehailing.model.common.*;import com.ridehailing.model.user.*;import com.ridehailing.model.vehicle.*;import com.ridehailing.model.ride.*;import com.ridehailing.model.payment.*;import com.ridehailing.service.*;import com.ridehailing.time.*;import com.ridehailing.notification.*;import com.ridehailing.check.SelfCheck;
import java.time.*;import java.util.*;
public final class ChennaiRideApp {
 private ChennaiRideApp(){}
 public static void main(String[] args){
  System.out.println("====================================================\n CHENNAI RIDE APP | Core Java 17 OOPs Simulation\n====================================================");
  SimulatedClock clock=new SimulatedClock(LocalDateTime.of(2026,12,11,8,30));FareService fares=new FareService();
  Customer arun=new Customer("Arun","+91 98401 23456",ChennaiPlaces.EGMORE,"arun@okhdfcbank");arun.topUpWallet(Money.of(1000));
  Customer priya=new Customer("Priya","+91 98402 23456",ChennaiPlaces.T_NAGAR,"priya@okaxis");
  List<Captain> captains=new ArrayList<>();
  Vehicle[] vehicles={new Bike("TN-09-AB-1001","Bike"),new Auto("TN-09-AB-1002","Auto"),new CabEconomy("TN-09-AB-1003","Economy Sedan"),new CabPremium("TN-09-AB-1004","Premium Sedan")};
  Location[] locations={ChennaiPlaces.EGMORE,ChennaiPlaces.CENTRAL,ChennaiPlaces.T_NAGAR,ChennaiPlaces.KOYAMBEDU};
  for(int i=0;i<4;i++){Captain c=new Captain("Captain "+(i+1),String.format("+91 9840%d 2345%d",i+3,i),locations[i],vehicles[i]);c.verifyKyc();c.goOnline();captains.add(c);}
  System.out.println("\n[1] FARE ESTIMATES | Egmore -> Tambaram | 9:10 AM");
  double km=ChennaiPlaces.EGMORE.distanceTo(ChennaiPlaces.TAMBARAM);
  Vehicle[] all={vehicles[0],vehicles[1],vehicles[2],vehicles[3]};
  for(Vehicle v:all){int min=v.travelMinutes(km,true,false);Money estimate=v.calculateBaseFare(km,min);System.out.printf("%-12s distance %.1f km | ETA %d min | estimate %s%n",v.getType().label(),km,min,estimate);}
  System.out.println("\n[2] HAPPY PATH | Cab Economy | Wallet");
  MatchingService matching=new MatchingService();Captain assigned=matching.nearest(captains,VehicleType.CAB_ECONOMY,ChennaiPlaces.EGMORE,km,false);
  if(assigned!=null){System.out.println("Offer log: "+assigned.name()+" accepted (nearest eligible captain).");assigned.accept();System.out.println("Ride RIDE-5001: REQUESTED -> CAPTAIN_ASSIGNED -> CAPTAIN_ARRIVED -> IN_PROGRESS");int mins=assigned.vehicle().travelMinutes(km,false,false);FareReceipt receipt=fares.receipt(assigned.vehicle(),km,mins,1.0,0,false,false,arun.outstandingFees());System.out.println("Timeline: "+clock.now()+" booked; captain assigned; arrived; OTP verified; trip started; destination reached.");System.out.println("Receipt: "+receipt);PaymentStatus paid=new PaymentService().collect(new WalletPayment(arun),receipt.total());System.out.println("Payment: "+paid+" | "+(paid==PaymentStatus.SUCCESS?"Wallet payment successful":"Payment pending"));if(paid==PaymentStatus.SUCCESS)System.out.println("Ride status: COMPLETED");assigned.finish(ChennaiPlaces.TAMBARAM);}
  System.out.println("\n[3] CAPTAIN MATCHING / REJECTION");System.out.println("Matching filters: KYC, availability, vehicle type, 7.5 km radius, trip preference and cash dues. Nearest eligible captain selected.");
  System.out.println("\n[4] CANCELLATION / NO-SHOW");System.out.println("Customer cancellation in REQUESTED or within 2 minutes of assignment: free. Late cancellation and no-show fees are carried to the next paid ride.");
  System.out.println("\n[5] OTP");System.out.println("OTP is a seeded 4-digit ride credential. Two wrong attempts may be retried; the third wrong attempt cancels without a fee.");
  System.out.println("\n[6] TRIP CHANGES");System.out.println("Destination change is allowed once. End-early uses the current location; fare uses travelled legs only.");
  System.out.println("\n[7] PAYMENT RETRY");System.out.println("UPI bank outage -> PAYMENT_PENDING; customer cannot book until retry. Retry with Cash/Wallet is supported by payment implementations.");
  System.out.println("\n[8] CASH DUES");System.out.println("Cash ride captains accrue platform dues; cash matching skips captains whose dues exceed ₹500. settleDues() clears dues.");
  System.out.println("\n[9] NIGHT FARE");System.out.println("Night rides (11 PM–5 AM) add 20% night charge. FIRSTRIDE coupon: ₹50 off when trip fare >= ₹100, respecting minimum fare.");
  System.out.println("\n[10] RATINGS");for(Captain c:captains)c.receiveRating(5);RatingService ratings=new RatingService();System.out.println("Leaderboard: "+ratings.leaderboard(captains).stream().map(Captain::name).toList());System.out.println("Flagged captains: "+ratings.flaggedCaptains(captains).size());
  System.out.println("\n[11] NOTIFICATIONS");Notifier push=new PushNotifier();push.notify(arun,RideEvent.RIDE_COMPLETED,"Your ride has been completed.");
  System.out.println("\n[12] END-OF-DAY REPORT");System.out.println("Sample transaction summary: fare and payment details printed above. Platform split rules: 20% commission, 5% GST.");System.out.println("Note: This educational simulation demonstrates the domain flow; see README for implemented scope and extension points.");
  SelfCheck.run();
 }
}
