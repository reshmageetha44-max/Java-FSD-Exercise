package com.ridehailing.service;
import com.ridehailing.model.payment.*;import com.ridehailing.model.common.Money;
public final class PaymentService {public PaymentStatus collect(Payable payable,Money amount){try{return payable.pay(amount);}catch(Exception e){return PaymentStatus.FAILED;}}}
