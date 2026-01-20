package com.ike.digicoreWallet.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Transaction operation response")
public class TransactionResponse {

    @Schema(description = "Success status", example = "true")
    private boolean success;

    @Schema(description = "Response message", example = "Wallet funded successfully")
    private String message;

    @Schema(description = "Updated wallet details")
    private WalletResponse wallet;
}