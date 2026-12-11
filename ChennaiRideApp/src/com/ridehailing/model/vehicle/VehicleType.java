package com.ridehailing.model.vehicle;
import com.ridehailing.model.common.Money;
public enum VehicleType {
 BIKE("Bike",1,20,25), AUTO("Auto",3,30,30), CAB_ECONOMY("Cab Economy",4,30,40), CAB_PREMIUM("Cab Premium",6,30,50);
 private final String label; private final int seats,lateCancel,noShow;
 VehicleType(String l,int s,int c,int n){label=l;seats=s;lateCancel=c;noShow=n;}
 public String label(){return label;} public int seats(){return seats;}
 public Money lateCancelFee(){return Money.of(lateCancel);} public Money noShowFee(){return Money.of(noShow);}
}
