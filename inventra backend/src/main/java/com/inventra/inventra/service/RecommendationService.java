package com.inventra.inventra.service;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RecommendationService {
    public List<String> generateRecommendations(Map<String,Object> analytics) {
        List<String> recs = new ArrayList<>();
        long soFreq = ((Number)analytics.getOrDefault("stockOutFrequency",0)).longValue();
        long low    = ((Number)analytics.getOrDefault("lowStockCount",0)).longValue();
        long out    = ((Number)analytics.getOrDefault("outOfStockCount",0)).longValue();
        @SuppressWarnings("unchecked") List<String> slow = (List<String>)analytics.getOrDefault("slowMovingItems", Collections.emptyList());
        @SuppressWarnings("unchecked") List<String> fast = (List<String>)analytics.getOrDefault("fastMovingItems", Collections.emptyList());
        if (soFreq>10) recs.add("High stock-out frequency. Increase reorder frequency or safety stock.");
        if (out>0)     recs.add(out+" product(s) out of stock. Immediate restocking required.");
        if (low>0)     recs.add(low+" product(s) below minimum level. Plan procurement soon.");
        if (!slow.isEmpty()) recs.add("Slow-moving: "+String.join(", ",slow)+". Consider discounts.");
        if (!fast.isEmpty()) recs.add("Fast-moving: "+String.join(", ",fast)+". Increase safety stock.");
        if (recs.isEmpty()) recs.add("Inventory levels are healthy. No critical actions required.");
        return recs;
    }
}