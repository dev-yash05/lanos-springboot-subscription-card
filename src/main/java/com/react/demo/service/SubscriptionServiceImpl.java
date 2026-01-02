package com.react.demo.service;

import com.react.demo.exception.NotFoundException;
import com.react.demo.model.Subscription;
import com.react.demo.repo.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Override
    public List<Subscription> getSubscriptions() {
        return subscriptionRepository.findAll();
    }

    @Override
    public Subscription getSubscription(Long id) {
        return subscriptionRepository.findById(id).orElseThrow(
                () -> new NotFoundException("Subscription with ID: "+ id + " not found!")
        );
    }

    @Override
    public Subscription createSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    @Override
    public Subscription updateSubscription(Subscription subscription, Long id) {
        Optional<Subscription> oldSubs = subscriptionRepository.findById(id);
        Subscription newSubs = null;
        if(oldSubs.isPresent()){
            newSubs = oldSubs.get();
            newSubs.setSubscriptionName(subscription.getSubscriptionName());
            newSubs.setDescription(subscription.getDescription());
            newSubs.setCta(subscription.getCta());
            newSubs.setFeatures(subscription.getFeatures());
            newSubs.setHint(subscription.getHint());
            newSubs.setTags(subscription.getTags());
            newSubs.setCostPrice(subscription.getCostPrice());
            newSubs.setSellingPrice(subscription.getSellingPrice());
            newSubs.setDiscount(subscription.getDiscount());

            return subscriptionRepository.save(newSubs);
        } else
            throw(new NotFoundException("Subscription with ID: "+ id + " not found!"));
    }
}
