package com.practice.MotivationalMessage.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
public class MotivationService {

        WebClient wc = WebClient.create();

        public Mono<Map<String,String>> gm(String currency, double amount){
            System.out.println(Thread.currentThread());
            String url = "https://motivational-spark-api.vercel,app/api/quotes/random";
            String currencyUrl = "https://api.frankfurter.dev/v2/rate/"
                    + currency + "/INR";
            System.out.println(currencyUrl);

            return wc.get()
                    .uri(currencyUrl)
                    .retrieve()
                    .bodyToMono(HashMap.class)
                    .flatMap(response ->{
                            System.out.println(response);
                            System.out.println(Thread.currentThread());
                            Map<String, String> result=new HashMap<>();
                            double rate = ((Number) response.get("rate")).doubleValue();
                            double convertedAmount = amount * rate;

                        result.put("status", "success");
                            result.put("Converted Amount", String.valueOf(convertedAmount));
                            return Mono.just(result);

                    })
                    .onErrorResume(err -> {
                        System.out.println("issue" + err);
                        Map<String, String> result = new HashMap<>();
                        result.put("status", "error");
                        result.put("errorMessage", "issue" + err);
                        return Mono.just(result);
                    });
        }
}
