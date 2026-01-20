package com.ike.digicoreWallet.service;


import com.ike.digicoreWallet.dto.CreateWalletRequest;
import com.ike.digicoreWallet.dto.TransactionRequest;
import com.ike.digicoreWallet.dto.WalletResponse;
import com.ike.digicoreWallet.entity.Wallet;
import com.ike.digicoreWallet.exceptions.InsufficientBalanceException;
import com.ike.digicoreWallet.exceptions.InvalidAmountException;
import com.ike.digicoreWallet.exceptions.WalletAlreadyExistsException;
import com.ike.digicoreWallet.exceptions.WalletNotFoundException;
import com.ike.digicoreWallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class WalletService {

    private final WalletRepository walletRepository;

    /**
     * Create a new wallet for a user
     */
    @Transactional
    public WalletResponse createWallet(CreateWalletRequest request) {
        log.info("Creating wallet for user: {}", request.getUserId());

        // Check if wallet already exists for this user
        if (walletRepository.existsByUserId(request.getUserId())) {
            throw new WalletAlreadyExistsException(
                    "Wallet already exists for user: " + request.getUserId()
            );
        }

        Wallet wallet = new Wallet(request.getUserId());
        Wallet savedWallet = walletRepository.save(wallet);

        log.info("Wallet created successfully with id: {}", savedWallet.getId());
        return mapToResponse(savedWallet);
    }

    /**
     * Fund a wallet by adding to its balance
     */
    @Transactional
    public WalletResponse fundWallet(Long walletId, TransactionRequest request) {
        log.info("Funding wallet {} with amount: {}", walletId, request.getAmount());

        validateAmount(request.getAmount());

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not Found " + walletId));

        BigDecimal newBalance = wallet.getBalance().add(request.getAmount());
        wallet.setBalance(newBalance);

        Wallet updatedWallet = walletRepository.save(wallet);

        log.info("Wallet {} funded successfully. New balance: {}",
                walletId, updatedWallet.getBalance());
        return mapToResponse(updatedWallet);
    }

    /**
     * Debit a wallet by subtracting from its balance
     */
    @Transactional
    public WalletResponse debitWallet(Long walletId, TransactionRequest request) {
        log.info("Debiting wallet {} with amount: {}", walletId, request.getAmount());

        validateAmount(request.getAmount());

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not Found " + walletId));

        // Check if wallet has sufficient balance
        if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    String.format("Insufficient balance. Available: %s, Required: %s",
                            wallet.getBalance(), request.getAmount())
            );
        }

        BigDecimal newBalance = wallet.getBalance().subtract(request.getAmount());
        wallet.setBalance(newBalance);

        Wallet updatedWallet = walletRepository.save(wallet);

        log.info("Wallet {} debited successfully. New balance: {}",
                walletId, updatedWallet.getBalance());
        return mapToResponse(updatedWallet);
    }

    /**
     * Get wallet details by ID
     */
    public WalletResponse getWalletById(Long walletId) {
        log.info("Fetching wallet details for id: {}", walletId);

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not Found " + walletId));

        return mapToResponse(wallet);
    }

    /**
     * Validate transaction amount
     */
    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0");
        }
    }

    /**
     * Map Wallet entity to WalletResponse DTO
     */
    private WalletResponse mapToResponse(Wallet wallet) {
        return new WalletResponse(
                wallet.getId(),
                wallet.getUserId(),
                wallet.getBalance(),
                wallet.getCreatedAt(),
                wallet.getUpdatedAt()
        );
    }
}