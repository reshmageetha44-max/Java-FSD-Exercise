package com.ridehailing.model.vehicle;
import com.ridehailing.model.common.Money;
public abstract class Cab extends Vehicle {
 protected Cab(String r,String m){super(r,m);} protected Cab(String r,String m,String c){super(r,m,c);}
 public double peakSpeedKmph(){return 32;} public boolean hasAirConditioning(){return true;} public abstract int luggageCapacity();
 public String toString(){return super.toString()+" AC";}
}
