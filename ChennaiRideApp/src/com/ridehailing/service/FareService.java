package com.ridehailing.service;
import com.ridehailing.model.common.Money;import com.ridehailing.model.ride.FareReceipt;import com.ridehailing.model.vehicle.Vehicle;
import java.math.*;
public final class FareService {
 public Money surge(double km,boolean peak,boolean hotspot,int demand,int supply){double s=1+(peak?.1:0)+(peak&&hotspot?.3:0);if(supply==0)s+=.5;else if(demand>supply)s+=.25*(demand-supply)/supply;return Money.of(BigDecimal.valueOf(Math.min(2,s)).setScale(1,RoundingMode.HALF_UP));}
 public FareReceipt receipt(Vehicle v,double km,long minutes,double surge,long wait,boolean night,boolean firstRide,Money oldFees){Money raw=v.calculateBaseFare(km,minutes);Money waiting=Money.of(Math.max(0,wait-3));Money surgeCharge=raw.times(surge-1);Money nightCharge=night?raw.plus(surgeCharge).percent(20):Money.ZERO;Money trip=raw.plus(waiting).plus(surgeCharge).plus(nightCharge);Money coupon=firstRide&&trip.compareTo(Money.of(100))>=0?Money.of(50):Money.ZERO;if(trip.minus(coupon).compareTo(v.calculateBaseFare(0,0))<0)coupon=trip.minus(v.calculateBaseFare(0,0));return new FareReceipt(raw,waiting,surgeCharge,nightCharge,coupon,oldFees);}
}
