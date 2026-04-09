package com.inventra.inventra.service;
import com.inventra.inventra.model.*;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {
    public Map<String,Object> analyzeInventory(List<Product> products, List<Transaction> transactions) {
        Map<String,Object> a = new LinkedHashMap<>();
        double totalValue = products.stream().mapToDouble(p->p.getUnitPrice().doubleValue()*p.getStockQuantity()).sum();
        Map<Long,Long> outCounts = transactions.stream().filter(t->t.getTransactionType()==TransactionType.STOCK_OUT)
                .collect(Collectors.groupingBy(Transaction::getProductId, Collectors.counting()));
        List<String> fast = products.stream()
                .sorted((x,y)->Long.compare(outCounts.getOrDefault(y.getId(),0L), outCounts.getOrDefault(x.getId(),0L)))
                .limit(5).map(Product::getName).collect(Collectors.toList());
        List<String> slow = products.stream().filter(p->outCounts.getOrDefault(p.getId(),0L)==0)
                .limit(5).map(Product::getName).collect(Collectors.toList());
        Map<String,Long> catWise = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.summingLong(Product::getStockQuantity)));
        a.put("totalProducts", products.size());
        a.put("totalStockValue", Math.round(totalValue*100.0)/100.0);
        a.put("lowStockCount", products.stream().filter(p->p.getStockQuantity()<p.getMinStockLevel()).count());
        a.put("outOfStockCount", products.stream().filter(p->p.getStockQuantity()==0).count());
        a.put("fastMovingItems", fast); a.put("slowMovingItems", slow);
        a.put("categoryWiseStock", catWise);
        a.put("stockOutFrequency", transactions.stream().filter(t->t.getTransactionType()==TransactionType.STOCK_OUT).count());
        a.put("totalTransactions", transactions.size());
        return a;
    }
}