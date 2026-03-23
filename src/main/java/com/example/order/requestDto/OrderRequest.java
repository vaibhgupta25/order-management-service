package com.example.order.requestDto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor

public class OrderRequest {
    @NotBlank(message = "Customer Name is Mandatory!")
    private String customerName;

    @NotNull(message = "Amount is Mandatory!")
    @Min(message = "Amount should be greater than 0", value = 1)
    private Double amount;
}
