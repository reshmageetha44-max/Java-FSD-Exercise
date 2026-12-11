package com.ridehailing.model.user;
import com.ridehailing.model.common.*; import java.util.*;
public final class Customer extends User {
 private static int next=1001; private final String upiId; private Money wallet=Money.ZERO,outstandingFees=Money.ZERO; private final Set<String> usedCoupons=new HashSet<>();
 public Customer(String n,String p,Location l,String upi){super("CUS-"+(next++),n,p,l);if(upi==null||!upi.contains("@"))throw new IllegalArgumentException("Invalid UPI ID");upiId=upi;}
 public String getRole(){return "Customer";} public Money walletBalance(){return wallet;} public Money outstandingFees(){return outstandingFees;}
 public void topUpWallet(Money m){if(m.isZero()||m.compareTo(Money.of(10000))>0)throw new IllegalArgumentException("Top-up must be positive and <= ₹10,000");wallet=wallet.plus(m);}
 public void debitWallet(Money m) throws IllegalStateException {if(wallet.compareTo(m)<0)throw new IllegalStateException("Insufficient wallet balance");wallet=wallet.minus(m);}
 public void addOutstandingFee(Money m){outstandingFees=outstandingFees.plus(m);} public void clearOutstandingFees(){outstandingFees=Money.ZERO;}
 public boolean useCoupon(String c){return usedCoupons.add(c);}
}
