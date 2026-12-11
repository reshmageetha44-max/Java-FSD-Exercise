package com.ridehailing.service;
import com.ridehailing.model.common.Money;
import java.time.LocalDate;
import java.util.*;

/** In-memory daily ledger. All amounts use Money/BigDecimal, never floating point. */
public final class EarningsService {
 public static final int GST_PERCENT=5,COMMISSION_PERCENT=20;
 public static final class DayEarnings {
  private Money gross=Money.ZERO, captainNet=Money.ZERO, commission=Money.ZERO, gst=Money.ZERO, cash=Money.ZERO, digital=Money.ZERO;
  public Money gross(){return gross;} public Money captainNet(){return captainNet;} public Money commission(){return commission;} public Money gst(){return gst;} public Money cash(){return cash;} public Money digital(){return digital;}
 }
 private final Map<String,Map<LocalDate,DayEarnings>> ledger=new TreeMap<>();
 public void record(String captainId,LocalDate day,Money gross,Money rideFare,Money tax,boolean cashPayment){
  DayEarnings d=ledger.computeIfAbsent(captainId,k->new TreeMap<>()).computeIfAbsent(day,k->new DayEarnings());
  Money commission=rideFare.percent(COMMISSION_PERCENT); d.gross=d.gross.plus(gross);d.commission=d.commission.plus(commission);
  d.captainNet=d.captainNet.plus(rideFare.minus(commission));d.gst=d.gst.plus(tax);
  if(cashPayment)d.cash=d.cash.plus(gross);else d.digital=d.digital.plus(gross);
 }
 public Map<String,Map<LocalDate,DayEarnings>> ledger(){Map<String,Map<LocalDate,DayEarnings>> copy=new TreeMap<>();ledger.forEach((k,v)->copy.put(k,Collections.unmodifiableMap(v)));return Collections.unmodifiableMap(copy);}
 public boolean isBalanced(){for(var byDay:ledger.values())for(DayEarnings d:byDay.values())if(!d.gross.equals(d.captainNet.plus(d.commission).plus(d.gst)) || !d.gross.equals(d.cash.plus(d.digital)))return false;return true;}
 public String report(){return "Captains="+ledger.size()+" | Books balanced="+(isBalanced()?"YES":"NO");}
}
