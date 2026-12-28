package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class JsonPrimitive extends com.google.gson.JsonElement {
    private final java.lang.Object value;

    public JsonPrimitive(java.lang.Boolean bool) {
        j$.util.Objects.requireNonNull(bool);
        this.value = bool;
    }

    private static boolean isIntegral(com.google.gson.JsonPrimitive jsonPrimitive) {
        java.lang.Object obj = jsonPrimitive.value;
        if (!(obj instanceof java.lang.Number)) {
            return false;
        }
        java.lang.Number number = (java.lang.Number) obj;
        return (number instanceof java.math.BigInteger) || (number instanceof java.lang.Long) || (number instanceof java.lang.Integer) || (number instanceof java.lang.Short) || (number instanceof java.lang.Byte);
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonPrimitive deepCopy() {
        return this;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || com.google.gson.JsonPrimitive.class != obj.getClass()) {
            return false;
        }
        com.google.gson.JsonPrimitive jsonPrimitive = (com.google.gson.JsonPrimitive) obj;
        if (this.value == null) {
            return jsonPrimitive.value == null;
        }
        if (isIntegral(this) && isIntegral(jsonPrimitive)) {
            return ((this.value instanceof java.math.BigInteger) || (jsonPrimitive.value instanceof java.math.BigInteger)) ? getAsBigInteger().equals(jsonPrimitive.getAsBigInteger()) : getAsNumber().longValue() == jsonPrimitive.getAsNumber().longValue();
        }
        java.lang.Object obj2 = this.value;
        if (obj2 instanceof java.lang.Number) {
            java.lang.Object obj3 = jsonPrimitive.value;
            if (obj3 instanceof java.lang.Number) {
                if ((obj2 instanceof java.math.BigDecimal) && (obj3 instanceof java.math.BigDecimal)) {
                    return getAsBigDecimal().compareTo(jsonPrimitive.getAsBigDecimal()) == 0;
                }
                double asDouble = getAsDouble();
                double asDouble2 = jsonPrimitive.getAsDouble();
                return asDouble == asDouble2 || (java.lang.Double.isNaN(asDouble) && java.lang.Double.isNaN(asDouble2));
            }
        }
        return obj2.equals(jsonPrimitive.value);
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigDecimal getAsBigDecimal() {
        java.lang.Object obj = this.value;
        return obj instanceof java.math.BigDecimal ? (java.math.BigDecimal) obj : com.google.gson.internal.NumberLimits.parseBigDecimal(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigInteger getAsBigInteger() {
        java.lang.Object obj = this.value;
        return obj instanceof java.math.BigInteger ? (java.math.BigInteger) obj : isIntegral(this) ? java.math.BigInteger.valueOf(getAsNumber().longValue()) : com.google.gson.internal.NumberLimits.parseBigInteger(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        return isBoolean() ? ((java.lang.Boolean) this.value).booleanValue() : java.lang.Boolean.parseBoolean(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
        return isNumber() ? getAsNumber().byteValue() : java.lang.Byte.parseByte(getAsString());
    }

    @Override // com.google.gson.JsonElement
    @java.lang.Deprecated
    public char getAsCharacter() {
        java.lang.String asString = getAsString();
        if (asString.isEmpty()) {
            throw new java.lang.UnsupportedOperationException("String value is empty");
        }
        return asString.charAt(0);
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
        return isNumber() ? getAsNumber().doubleValue() : java.lang.Double.parseDouble(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
        return isNumber() ? getAsNumber().floatValue() : java.lang.Float.parseFloat(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
        return isNumber() ? getAsNumber().intValue() : java.lang.Integer.parseInt(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
        return isNumber() ? getAsNumber().longValue() : java.lang.Long.parseLong(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public java.lang.Number getAsNumber() {
        java.lang.Object obj = this.value;
        if (obj instanceof java.lang.Number) {
            return (java.lang.Number) obj;
        }
        if (obj instanceof java.lang.String) {
            return new com.google.gson.internal.LazilyParsedNumber((java.lang.String) obj);
        }
        throw new java.lang.UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
        return isNumber() ? getAsNumber().shortValue() : java.lang.Short.parseShort(getAsString());
    }

    @Override // com.google.gson.JsonElement
    public java.lang.String getAsString() {
        java.lang.Object obj = this.value;
        if (obj instanceof java.lang.String) {
            return (java.lang.String) obj;
        }
        if (isNumber()) {
            return getAsNumber().toString();
        }
        if (isBoolean()) {
            return ((java.lang.Boolean) this.value).toString();
        }
        throw new java.lang.AssertionError("Unexpected value type: " + this.value.getClass());
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.value == null) {
            return 31;
        }
        if (isIntegral(this)) {
            doubleToLongBits = getAsNumber().longValue();
        } else {
            java.lang.Object obj = this.value;
            if (!(obj instanceof java.lang.Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = java.lang.Double.doubleToLongBits(getAsNumber().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public boolean isBoolean() {
        return this.value instanceof java.lang.Boolean;
    }

    public boolean isNumber() {
        return this.value instanceof java.lang.Number;
    }

    public boolean isString() {
        return this.value instanceof java.lang.String;
    }

    public JsonPrimitive(java.lang.Number number) {
        j$.util.Objects.requireNonNull(number);
        this.value = number;
    }

    public JsonPrimitive(java.lang.String str) {
        j$.util.Objects.requireNonNull(str);
        this.value = str;
    }

    public JsonPrimitive(java.lang.Character ch) {
        j$.util.Objects.requireNonNull(ch);
        this.value = ch.toString();
    }
}
