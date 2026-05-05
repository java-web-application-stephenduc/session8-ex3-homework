package com.re.ex.dto.impl;
import com.re.ex.dto.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WithdrawRequestDTO {

    @NotNull(message = "Số tiền rút không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    private String bankAccountId;
}