package com.charter.example.shopping.rewards.controller;

import com.charter.example.shopping.rewards.model.Customer;
import com.charter.example.shopping.rewards.model.RewardPoints;
import com.charter.example.shopping.rewards.model.Transaction;
import com.charter.example.shopping.rewards.service.CustomerService;
import com.charter.example.shopping.rewards.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @Autowired
    private RewardService rewardService;

    @PostMapping("/add")
    public Customer addCustomerDetails(@RequestBody Customer customer) {
        return customerService.addCustomerDetails(customer);
    }

    @GetMapping("/{id}")
    public Optional<Customer> getCustomerById(@PathVariable long id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping("/transaction")
    public Transaction addTransactionDetails(@RequestBody Transaction transaction) {
        return customerService.addCustomerTransaction(transaction);
    }

    @GetMapping("/rewards/{id}")
    public RewardPoints getCustomerRewardsById(@PathVariable Long id) {
        Customer customer = customerService.getCustomerById(id).orElseThrow(() -> new RuntimeException("No customer found !!"));

        return rewardService.calculateRewardPointsForEachCustomer(customer);


    }

    @GetMapping("/transaction/{id}")
    public List<Transaction> getCustomerTransactionsById(@PathVariable long id) {
        return customerService.getCustomerTransactions(id);
    }

}

