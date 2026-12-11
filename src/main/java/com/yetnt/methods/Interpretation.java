package com.yetnt.methods;

public final class Interpretation extends BasicInterpretation {
    private final boolean isValid;

    public Interpretation(String interpretation, boolean isValid) {
        super(interpretation);
        this.isValid = isValid;
    }

    @Override
    public boolean isValid() {
        return isValid;
    }
}
