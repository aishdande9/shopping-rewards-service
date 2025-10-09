package com.charter.example.shopping.rewards.service;

import com.charter.example.shopping.rewards.model.Customer;
import com.charter.example.shopping.rewards.model.RewardPoints;
import com.charter.example.shopping.rewards.model.Transaction;
import com.charter.example.shopping.rewards.repository.CustomerRepository;
import com.charter.example.shopping.rewards.repository.RewardPointsRepository;
import com.charter.example.shopping.rewards.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.HashMap;

@Service
public class RewardService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private RewardPointsRepository rewardPointsRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    public int calculateCustomerReward(double amount) {
        int points = 0;
        if (amount > 100) {

            points += (int) ((amount - 100) * 2);
            points += 50;
        } else if (amount > 50) {
            points += (int) (amount - 50);

        }

        return points;
    }


    //calculating  reward points for each customer

    public RewardPoints calculateRewardPointsForEachCustomer(Customer customer) {
        HashMap<String, Integer> monthlyPoints = new HashMap<>();
        int totalPoints = 0;
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");

        for (Transaction transactions : customer.getTransactions()) {
            if (transactions.getTransactionDate() == null) {
                continue;
            }
            int points = calculateCustomerReward(transactions.getAmount());
            String monthKey = dateFormat.format(transactions.getTransactionDate());
            if (monthlyPoints.containsKey(monthKey)) {
                monthlyPoints.put(monthKey, monthlyPoints.get(monthKey) + points);
            } else {
                monthlyPoints.put(monthKey, points);
            }
            totalPoints += points;
        }
//checking customer has reward points in the database
        RewardPoints rewardPoints = rewardPointsRepository.findByCustomer(customer);

        if (rewardPoints == null) {
            rewardPoints = new RewardPoints();
        }
        rewardPoints.setCustomer(customer);
        rewardPoints.setName(customer.getName());
        rewardPoints.setMonthlyPoints(monthlyPoints);
        rewardPoints.setTotalPoints(totalPoints);

        customer.setRewardPoints(rewardPoints);

        rewardPointsRepository.save(rewardPoints);

        return rewardPoints;

    }
}
