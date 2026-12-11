package com.ridehailing.model.user;
import com.ridehailing.model.common.*; import com.ridehailing.model.vehicle.*;
public final class Captain extends User {
 private static int next=2001; private final Vehicle vehicle; private boolean kyc,online,busy; private double maxTripKm=60; private Money dues=Money.ZERO;
 public Captain(String n,String p,Location l,Vehicle v){this(n,p,l,v,60);}
 public Captain(String n,String p,Location l,Vehicle v,double max){super("CAP-"+(next++),n,p,l);vehicle=v;maxTripKm=max;}
 public String getRole(){return "Captain";} public Vehicle vehicle(){return vehicle;} public boolean available(){return kyc&&online&&!busy;} public boolean kyc(){return kyc;} public void verifyKyc(){kyc=true;} public void goOnline(){if(!kyc)throw new IllegalStateException("KYC pending");online=true;} public void goOffline(){if(busy)throw new IllegalStateException("Captain is on a ride");online=false;} public void accept(){busy=true;} public void finish(Location at){moveTo(at);busy=false;} public double maxTripKm(){return maxTripKm;} public Money dues(){return dues;} public void addDues(Money m){dues=dues.plus(m);} public void settleDues(){dues=Money.ZERO;}
}
