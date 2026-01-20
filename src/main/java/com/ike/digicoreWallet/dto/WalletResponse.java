package com.ike.digicoreWallet.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Wallet details response")
public class WalletResponse {

    @Schema(description = "Wallet ID", example = "1")
    private Long id;

    @Schema(description = "User ID associated with the wallet", example = "user123")
    private String userId;

    @Schema(description = "Current wallet balance", example = "500.75")
    private BigDecimal balance;

    @Schema(description = "Wallet creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp")
    private LocalDateTime updatedAt;
}