package com.yetnt.methods;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

sealed public class BasicInterpretation permits Interpretation {
    @Nullable
    private final String interpretation;

    public BasicInterpretation(
            @Nullable String interpretation
    ) {
        this.interpretation = interpretation;
    }

    @Contract(pure = true)
    public boolean isValid() {
        return !interpIsNull();
    }

    @Contract(pure = true)
    public boolean interpIsNull() {
        return interpretation == null;
    }

    @Nullable
    public String interpretation() {
        return interpretation;
    }
}
