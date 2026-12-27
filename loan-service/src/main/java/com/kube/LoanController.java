package com.kube;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;

@RestController
public class LoanController {

    // In Kubernetes this is the Service name, no IP or port needed
    @Value("${payment.url:http://payment-service}")
    private String paymentUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/repay")
    public Map<String, Object> repay(@RequestParam String loanId,
                                     @RequestParam BigDecimal amount) {

        String url = paymentUrl + "/pay?loanId=" + loanId + "&amount=" + amount;
        Map payment = restTemplate.postForObject(url, null, Map.class);

        Map<String, Object> response = new HashMap<>();
        response.put("loanPod", getHostName());
        response.put("payment", payment);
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