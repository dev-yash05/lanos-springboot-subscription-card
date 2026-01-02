package com.react.demo.service;

import com.react.demo.model.Subscription;

import java.util.List;

public interface SubscriptionService {
    public List<Subscription> getSubscriptions();
    public Subscription getSubscription(Long id);
    public Subscription createSubscription(Subscription subscription);
    public Subscription updateSubscription(Subscription subscription, Long id);
}
