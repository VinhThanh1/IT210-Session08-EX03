package com.re.ss8bai3;


import jakarta.validation.constraints.NotNull;

public class Dto {

    @NotNull(message = "Vui lòng nhập số tiền cần rút")
    @MultipleOfTen
    private Long withdrawAmount;

}
