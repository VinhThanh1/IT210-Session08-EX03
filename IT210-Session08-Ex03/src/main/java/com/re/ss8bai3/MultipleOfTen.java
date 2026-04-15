package com.re.ss8bai3;



import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MultipleOfTenValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOfTen {
    String message() default "Số tiền phải từ 50k và là bội số của 10k";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
