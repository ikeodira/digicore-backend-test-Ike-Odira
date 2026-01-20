package com.ike.digicoreWallet.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Create Wallet Request
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request to create a new wallet")
public class CreateWalletRequest {

    @NotBlank(message = "User ID cannot be blank")
    @Schema(description = "Unique identifier for the user", example = "user123")
    private String userId;
}