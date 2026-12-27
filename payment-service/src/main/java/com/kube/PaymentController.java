package com.kube;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
public class PaymentController {

    @PostMapping("/pay")
    public Map<String, Object> pay(@RequestParam String loanId,
                                   @RequestParam BigDecimal amount) {

        Map<String, Object> response = new HashMap<>();
        response.put("paymentId", UUID.randomUUID().toString());
        response.put("loanId", loanId);
        response.put("amount", amount);
        response.put("status", "PAID");
        response.put("paymentPod", getHostName());
        return response;
    }

    // Returns the machine name. Inside Kubernetes, this is the pod name.
    private String getHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            return "unknown";
        }
    }
}