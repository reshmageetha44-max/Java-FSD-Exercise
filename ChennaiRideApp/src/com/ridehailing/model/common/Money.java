package com.ridehailing.model.common;
import java.math.*;
import java.util.Objects;
public final class Money implements Comparable<Money> {
 private final BigDecimal amount;
 public static final Money ZERO = new Money(BigDecimal.ZERO);
 private Money(BigDecimal v){ if(v.signum()<0) throw new IllegalArgumentException("Money cannot be negative"); amount=v.setScale(2,RoundingMode.HALF_UP); }
 public static Money of(long v){return new Money(BigDecimal.valueOf(v));}
 public static Money of(String v){return new Money(new BigDecimal(v));}
 public static Money of(BigDecimal v){return new Money(v);}
 public Money plus(Money m){return new Money(amount.add(m.amount));}
 public Money minus(Money m){return new Money(amount.subtract(m.amount));}
 public Money times(double n){return new Money(amount.multiply(BigDecimal.valueOf(n)));}
 public Money percent(int p){return new Money(amount.multiply(BigDecimal.valueOf(p)).divide(BigDecimal.valueOf(100),2,RoundingMode.HALF_UP));}
 public boolean isZero(){return amount.signum()==0;}
 public boolean isGreaterThan(Money m){return compareTo(m)>0;}
 public BigDecimal decimal(){return amount;}
 public int compareTo(Money m){return amount.compareTo(m.amount);}
 public boolean equals(Object o){return o instanceof Money m && amount.compareTo(m.amount)==0;}
 public int hashCode(){return amount.stripTrailingZeros().hashCode();}
 public String toString(){return "₹"+amount.setScale(2,RoundingMode.HALF_UP).toPlainString();}
}
