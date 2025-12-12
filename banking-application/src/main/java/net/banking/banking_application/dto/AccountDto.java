package net.banking.banking_application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

/*
@Data
@NoArgsConstructor
@AllArgsConstructor

@JsonPropertyOrder({ "id", "accountHolderName", "balance" })
public class AccountDto {
    private Long id;
    private String accountHolderName;
    private double  balance;

}
*/

public record  AccountDto(
        Long id,
        @NotBlank(message = "Account holder name is required")
        String accountHolderName,
        @Positive(message = "balance must be greater than zero")
        Double  balance) {
    }