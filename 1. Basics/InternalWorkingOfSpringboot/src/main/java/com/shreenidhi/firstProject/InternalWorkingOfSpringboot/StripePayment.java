package com.shreenidhi.firstProject.InternalWorkingOfSpringboot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/*
We can also use below annotations instead of @Component:
@Service
@RestController
@Repository
@Controller
As all these annotations are the meta annotations of @Component.
*/
@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "stripe")
public class StripePayment implements PaymentService {

    @Override
    public String pay() {
        String payment = "Stripe Payment";
        System.out.println("Paying from.... "+payment);
        return payment;
    }
}
