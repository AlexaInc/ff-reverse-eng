package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultClaims extends io.jsonwebtoken.impl.JwtMap implements io.jsonwebtoken.Claims {
    private static final java.lang.String CONVERSION_ERROR_MSG = "Cannot convert existing claim value of type '%s' to desired type '%s'. JJWT only converts simple String, Date, Long, Integer, Short and Byte types automatically. Anything more complex is expected to be already converted to your desired type by the JSON Deserializer implementation. You may specify a custom Deserializer for a JwtParser with the desired conversion configuration via the JwtParserBuilder.deserializeJsonWith() method. See https://github.com/jwtk/jjwt#custom-json-processor for more information. If using Jackson, you can specify custom claim POJO types as described in https://github.com/jwtk/jjwt#json-jackson-custom-types";

    public DefaultClaims() {
    }

    private <T> T castClaimValue(java.lang.Object obj, java.lang.Class<T> cls) {
        if (obj instanceof java.lang.Integer) {
            int intValue = ((java.lang.Integer) obj).intValue();
            if (cls == java.lang.Long.class) {
                obj = java.lang.Long.valueOf(intValue);
            } else if (cls == java.lang.Short.class && -32768 <= intValue && intValue <= 32767) {
                obj = java.lang.Short.valueOf((short) intValue);
            } else if (cls == java.lang.Byte.class && -128 <= intValue && intValue <= 127) {
                obj = java.lang.Byte.valueOf((byte) intValue);
            }
        }
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        throw new io.jsonwebtoken.RequiredTypeException(java.lang.String.format(CONVERSION_ERROR_MSG, obj.getClass(), cls));
    }

    private static boolean isSpecDate(java.lang.String str) {
        return io.jsonwebtoken.Claims.EXPIRATION.equals(str) || io.jsonwebtoken.Claims.ISSUED_AT.equals(str) || io.jsonwebtoken.Claims.NOT_BEFORE.equals(str);
    }

    @Override // io.jsonwebtoken.Claims
    public <T> T get(java.lang.String str, java.lang.Class<T> cls) {
        java.lang.Object obj = get(str);
        if (obj == null) {
            return null;
        }
        if (java.util.Date.class.equals(cls)) {
            obj = isSpecDate(str) ? io.jsonwebtoken.impl.JwtMap.toSpecDate(obj, str) : io.jsonwebtoken.impl.JwtMap.toDate(obj, str);
        }
        return (T) castClaimValue(obj, cls);
    }

    @Override // io.jsonwebtoken.Claims
    public java.lang.String getAudience() {
        return getString(io.jsonwebtoken.Claims.AUDIENCE);
    }

    @Override // io.jsonwebtoken.Claims
    public java.util.Date getExpiration() {
        return (java.util.Date) get(io.jsonwebtoken.Claims.EXPIRATION, java.util.Date.class);
    }

    @Override // io.jsonwebtoken.Claims
    public java.lang.String getId() {
        return getString(io.jsonwebtoken.Claims.ID);
    }

    @Override // io.jsonwebtoken.Claims
    public java.util.Date getIssuedAt() {
        return (java.util.Date) get(io.jsonwebtoken.Claims.ISSUED_AT, java.util.Date.class);
    }

    @Override // io.jsonwebtoken.Claims
    public java.lang.String getIssuer() {
        return getString(io.jsonwebtoken.Claims.ISSUER);
    }

    @Override // io.jsonwebtoken.Claims
    public java.util.Date getNotBefore() {
        return (java.util.Date) get(io.jsonwebtoken.Claims.NOT_BEFORE, java.util.Date.class);
    }

    @Override // io.jsonwebtoken.Claims
    public java.lang.String getSubject() {
        return getString(io.jsonwebtoken.Claims.SUBJECT);
    }

    public DefaultClaims(java.util.Map<java.lang.String, ?> map) {
        super(map);
    }

    @Override // io.jsonwebtoken.impl.JwtMap, java.util.Map
    public java.lang.Object put(java.lang.String str, java.lang.Object obj) {
        return ((obj instanceof java.util.Date) && isSpecDate(str)) ? setDateAsSeconds(str, (java.util.Date) obj) : super.put(str, obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.jsonwebtoken.ClaimsMutator
    public io.jsonwebtoken.Claims setAudience(java.lang.String str) {
        setValue(io.jsonwebtoken.Claims.AUDIENCE, str);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.jsonwebtoken.ClaimsMutator
    public io.jsonwebtoken.Claims setExpiration(java.util.Date date) {
        setDateAsSeconds(io.jsonwebtoken.Claims.EXPIRATION, date);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.jsonwebtoken.ClaimsMutator
    public io.jsonwebtoken.Claims setId(java.lang.String str) {
        setValue(io.jsonwebtoken.Claims.ID, str);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.jsonwebtoken.ClaimsMutator
    public io.jsonwebtoken.Claims setIssuedAt(java.util.Date date) {
        setDateAsSeconds(io.jsonwebtoken.Claims.ISSUED_AT, date);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.jsonwebtoken.ClaimsMutator
    public io.jsonwebtoken.Claims setIssuer(java.lang.String str) {
        setValue(io.jsonwebtoken.Claims.ISSUER, str);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.jsonwebtoken.ClaimsMutator
    public io.jsonwebtoken.Claims setNotBefore(java.util.Date date) {
        setDateAsSeconds(io.jsonwebtoken.Claims.NOT_BEFORE, date);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.jsonwebtoken.ClaimsMutator
    public io.jsonwebtoken.Claims setSubject(java.lang.String str) {
        setValue(io.jsonwebtoken.Claims.SUBJECT, str);
        return this;
    }
}
