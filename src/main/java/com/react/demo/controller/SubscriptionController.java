package com.react.demo.controller;

import com.react.demo.model.Subscription;
import com.react.demo.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    @GetMapping("/subscriptions/{id}")
    ResponseEntity<Subscription> getSubscription(@PathVariable Long id){
        return ResponseEntity.ok(subscriptionService.getSubscription(id));
    }

    @GetMapping("/subscriptions")
    ResponseEntity<List<Subscription>> getSubscriptions(){
        return ResponseEntity.ok(subscriptionService.getSubscriptions());
    }

    @PostMapping("/subscriptions")
    ResponseEntity<Subscription> createSubscription(@RequestBody Subscription subscription){
        return ResponseEntity.accepted().body(subscriptionService.createSubscription(subscription));
    }

    @PutMapping("/subscriptions/{id}/u")
    ResponseEntity<Subscription> updateSubscription(@RequestBody Subscription subscription, @PathVariable Long id){
        return ResponseEntity.accepted().body(subscriptionService.updateSubscription(subscription, id));
    }

}
