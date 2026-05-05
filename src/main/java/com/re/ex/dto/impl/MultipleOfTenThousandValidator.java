package com.re.ex.dto.impl;
import com.re.ex.dto.MultipleOfTenThousand;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator implements ConstraintValidator<MultipleOfTenThousand, Long> {

    private static final long MIN_AMOUNT = 50000;
    private static final long STEP = 10000;

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        context.disableDefaultConstraintViolation();
        if (value < MIN_AMOUNT) {
            context.buildConstraintViolationWithTemplate("Số tiền rút tối thiểu phải từ 50,000 VNĐ")
                    .addConstraintViolation();
            return false;
        }
        if (value % STEP != 0) {
            context.buildConstraintViolationWithTemplate("Số tiền phải là bội số của 10,000 VNĐ (Ví dụ: 60,000, 100,000)")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}
