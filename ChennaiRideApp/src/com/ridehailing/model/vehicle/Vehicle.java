package com.ridehailing.model.vehicle;
import com.ridehailing.model.common.Money;
public abstract class Vehicle {
 private final String registrationNumber,model,colour;
 protected Vehicle(String r,String m,String c){if(r==null||!r.matches("TN-\\d{2}-[A-Z]{1,2}-\\d{4}"))throw new IllegalArgumentException("Use Tamil Nadu plate TN-09-AB-1234");registrationNumber=r;model=m;colour=c;}
 protected Vehicle(String r,String m){this(r,m,"White");}
 public abstract VehicleType getType(); protected abstract Money baseFare(); protected abstract Money perKmRate(); protected abstract Money perMinuteRate(); protected abstract Money minimumFare(); public abstract int seatCapacity(); public abstract double averageSpeedKmph(); public abstract double peakSpeedKmph();
 public final Money calculateBaseFare(double km,long min){Money v=baseFare().plus(perKmRate().times(km)).plus(perMinuteRate().times(min));return v.compareTo(minimumFare())<0?minimumFare():v;}
 public int travelMinutes(double km,boolean peak,boolean congested){double speed=peak?peakSpeedKmph():averageSpeedKmph();if(peak&&congested)speed*=.6;return Math.max(1,(int)Math.ceil(km/speed*60));}
 public String registrationNumber(){return registrationNumber;} public String toString(){return getType().label()+" "+registrationNumber+" ("+model+", "+colour+")";}
}
