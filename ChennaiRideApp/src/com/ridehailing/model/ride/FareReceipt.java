package com.ridehailing.model.ride;
import com.ridehailing.model.common.Money;
public final class FareReceipt {
 private final Money fare,waiting,surge,night,coupon,previousFees,gst,subtotal,total;
 public FareReceipt(Money fare,Money waiting,Money surge,Money night,Money coupon,Money previousFees){this.fare=fare;this.waiting=waiting;this.surge=surge;this.night=night;this.coupon=coupon;this.previousFees=previousFees;Money trip=fare.plus(waiting).plus(surge).plus(night);Money discount=coupon.compareTo(trip)>0?trip:coupon;subtotal=trip.minus(discount).plus(previousFees);gst=subtotal.percent(5);total=subtotal.plus(gst);}
 public Money total(){return total;} public Money subtotal(){return subtotal;} public Money gst(){return gst;}
 public String toString(){return "Fare "+fare+", waiting "+waiting+", surge "+surge+", night "+night+", coupon -"+coupon+", previous fees "+previousFees+", GST "+gst+" => TOTAL "+total;}
}
