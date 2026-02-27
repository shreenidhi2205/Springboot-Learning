package com.shreenidhi.firstProject.InternalWorkingOfSpringboot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Conditional;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="payment.provider", havingValue = "razorpay")
public class RazorPayPayment implements PaymentService{

    public String pay(){
      String payment = "RazorPay Payment";
      System.out.println("Payment from : "+payment);
      return payment;
    }
}
