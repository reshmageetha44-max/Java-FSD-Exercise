package com.ridehailing.model.payment;
import com.ridehailing.model.common.Money;
public interface Payable { PaymentStatus pay(Money amount) throws Exception; PaymentMethod method(); PaymentStatus status(); String resultMessage(); }
