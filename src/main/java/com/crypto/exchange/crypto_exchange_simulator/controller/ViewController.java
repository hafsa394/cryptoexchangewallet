package com.crypto.exchange.crypto_exchange_simulator.controller;

import com.crypto.exchange.crypto_exchange_simulator.model.Transaction;
import com.crypto.exchange.crypto_exchange_simulator.repos.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;

@Controller
public class ViewController {

    @Autowired
    private TransactionRepository transactionRepository;

    private static final double INITIAL_BALANCE = 1_000_000.0;
    
    // Helper method to calculate the current balance from the database
    private double getCurrentBalance() {
        return INITIAL_BALANCE - transactionRepository.findAll().stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    @GetMapping({"/", "/login"})
    public String showLoginPage() {
        return "index";
    }

    @PostMapping("/login")
    public String handleLogin() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String showDashboardPage(Model model) {
        model.addAttribute("username", "Hafsa");
        model.addAttribute("balance", getCurrentBalance());
        model.addAttribute("transactions", transactionRepository.findAll());
        return "dashboard";
    }
    
    @GetMapping("/transaction")
    public String showTransactionPage(Model model) {
        model.addAttribute("balance", getCurrentBalance());
        model.addAttribute("transactions", transactionRepository.findAll());
        return "transaction";
    }

    @PostMapping("/transaction/add")
    public String addTransaction(@RequestParam String coinName,
                                 @RequestParam String txName,
                                 @RequestParam String txAddress,
                                 @RequestParam Double txAmount,
                                 RedirectAttributes redirectAttributes) {
        
        if (txAmount > getCurrentBalance()) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Insufficient Balance!");
            return "redirect:/transaction";
        }

        saveTransaction(coinName, txName, txAddress, txAmount);
        redirectAttributes.addFlashAttribute("successMessage", "✅ Transaction Successful!");
        return "redirect:/transaction";
    }
    
    @PostMapping("/transaction/trade")
    public String tradeFromModal(@RequestParam String coinName,
                                 @RequestParam String txName,
                                 @RequestParam String txAddress,
                                 @RequestParam Double txAmount,
                                 RedirectAttributes redirectAttributes) {

        if (txAmount > getCurrentBalance()) {
            redirectAttributes.addFlashAttribute("errorMessage", "❌ Insufficient Balance!");
            return "redirect:/dashboard";
        }

        saveTransaction(coinName, txName, txAddress, txAmount);
        redirectAttributes.addFlashAttribute("successMessage", "✅ Trade Successful!");
        return "redirect:/dashboard";
    }

    @PostMapping("/transaction/delete")
    public String deleteTransaction(@RequestParam Long id, RedirectAttributes redirectAttributes) {
        transactionRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "🗑️ Transaction Deleted!");
        return "redirect:/dashboard";
    }
    
    private void saveTransaction(String coinName, String txName, String txAddress, Double txAmount) {
        Transaction newTransaction = new Transaction();
        newTransaction.setCoinName(coinName);
        newTransaction.setFullName(txName);
        newTransaction.setAddress(txAddress);
        newTransaction.setAmount(txAmount);
        newTransaction.setTransactionDate(new Date());
        transactionRepository.save(newTransaction);
    }
}