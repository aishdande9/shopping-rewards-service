package com.charter.example.shopping.rewards.service;

import com.charter.example.shopping.rewards.model.Customer;
import com.charter.example.shopping.rewards.model.RewardPoints;
import com.charter.example.shopping.rewards.model.Transaction;
import com.charter.example.shopping.rewards.repository.CustomerRepository;
import com.charter.example.shopping.rewards.repository.RewardPointsRepository;
import com.charter.example.shopping.rewards.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private RewardPointsRepository rewardPointsRepository;
    @Autowired
    private TransactionRepository transactionRepository;


    public Customer addCustomerDetails(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomerDetails() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(long id) {
        return customerRepository.findById(id);
    }

    public void deleteCustomerById(long id) {
        // Fetch customer by id
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Delete associated reward points first
        RewardPoints rp = rewardPointsRepository.findByCustomer(customer);
        if (rp != null) {
            rewardPointsRepository.delete(rp);
        }
        customerRepository.delete(customer);
    }


    public Transaction addCustomerTransaction(Transaction transaction) {
        // Fetch the full customer from DB
        Long customerId = transaction.getCustomer().getId();
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        transaction.setCustomer(customer);

        return transactionRepository.save(transaction);
    }


    public List<Transaction> getCustomerTransactions(long id) {
        return transactionRepository.findByCustomerId(id);
    }
}
