package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Schema(
    name="Accounts",
    description = "Schema to hold Account information"
)
@Data
public class AccountsDto {

    @Schema(
        description = "Account number of Eazy bank account",
        example = "3671287212"
    )
    @NotEmpty(message = "Account number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be a 10 digits number")
    private Long accountNumber;

    @Schema(
        description = "Account type of Eazy bank account",
        example = "Savings"
    )
    @NotEmpty(message = "Account type can not be null or empty")
    private String accountType;

    @Schema(
        description = "Eazy Bank branch address"
    )
    @NotEmpty(message = "Branch address can not be null or empty")
    private String branchAddress;
}
