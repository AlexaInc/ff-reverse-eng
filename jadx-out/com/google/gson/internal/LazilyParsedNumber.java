package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class LazilyParsedNumber extends java.lang.Number {
    private final java.lang.String value;

    public LazilyParsedNumber(java.lang.String str) {
        this.value = str;
    }

    private java.math.BigDecimal asBigDecimal() {
        return com.google.gson.internal.NumberLimits.parseBigDecimal(this.value);
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
        throw new java.io.InvalidObjectException("Deserialization is unsupported");
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return asBigDecimal();
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return java.lang.Double.parseDouble(this.value);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.gson.internal.LazilyParsedNumber) {
            return this.value.equals(((com.google.gson.internal.LazilyParsedNumber) obj).value);
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return java.lang.Float.parseFloat(this.value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return java.lang.Integer.parseInt(this.value);
            } catch (java.lang.NumberFormatException unused) {
                return (int) java.lang.Long.parseLong(this.value);
            }
        } catch (java.lang.NumberFormatException unused2) {
            return asBigDecimal().intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return java.lang.Long.parseLong(this.value);
        } catch (java.lang.NumberFormatException unused) {
            return asBigDecimal().longValue();
        }
    }

    public java.lang.String toString() {
        return this.value;
    }
}
