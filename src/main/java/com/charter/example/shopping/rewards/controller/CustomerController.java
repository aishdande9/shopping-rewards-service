package com.charter.example.shopping.rewards.controller;

import com.charter.example.shopping.rewards.model.Customer;
import com.charter.example.shopping.rewards.model.RewardPoints;
import com.charter.example.shopping.rewards.model.Transaction;
import com.charter.example.shopping.rewards.service.CustomerService;
import com.charter.example.shopping.rewards.service.RewardService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@Tag(name = "CustomerRewards API", description = "Operations for managing customer rewards")
@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @Autowired
    private RewardService rewardService;

    @PostMapping("/add")
    public ResponseEntity<Customer> addCustomerDetails(@Valid @RequestBody Customer customer) {
        Customer saveCustomer = customerService.addCustomerDetails(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveCustomer);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Customer>> getAllCustomerDetails() {
        List<Customer> customerList = customerService.getAllCustomerDetails();
        return ResponseEntity.ok(customerList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable long id) {
        Optional<Customer> customerId = customerService.getCustomerById(id);
        if (customerId.isPresent()) {
            return ResponseEntity.ok(customerId.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("customer not found with :" + customerId);
    }

    @PostMapping("/transaction")
    public ResponseEntity<Transaction> addTransactionDetails(@Valid @RequestBody Transaction transaction) {
        Transaction transaction1 = customerService.addCustomerTransaction(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction1);
    }

    @GetMapping("/rewards/{id}")
    public ResponseEntity<RewardPoints> getCustomerRewardsById(@PathVariable long id) {
        Customer customer = customerService.getCustomerById(id).orElseThrow(() -> new RuntimeException("No customer found !!"));

        return ResponseEntity.ok(rewardService.calculateRewardPointsForEachCustomer(customer));


    }

    @GetMapping("/transaction/{id}")
    public ResponseEntity<List<Transaction>> getCustomerTransactionsById(@PathVariable long id) {
        return ResponseEntity.ok(customerService.getCustomerTransactions(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerById(@PathVariable long id) {
        customerService.deleteCustomerById(id);
        return ResponseEntity.noContent().build();
    }
}

