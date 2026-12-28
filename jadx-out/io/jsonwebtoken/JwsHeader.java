package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface JwsHeader<T extends io.jsonwebtoken.JwsHeader<T>> extends io.jsonwebtoken.Header<T> {
    public static final java.lang.String ALGORITHM = "alg";
    public static final java.lang.String CRITICAL = "crit";
    public static final java.lang.String JSON_WEB_KEY = "jwk";
    public static final java.lang.String JWK_SET_URL = "jku";
    public static final java.lang.String KEY_ID = "kid";
    public static final java.lang.String X509_CERT_CHAIN = "x5c";
    public static final java.lang.String X509_CERT_SHA1_THUMBPRINT = "x5t";
    public static final java.lang.String X509_CERT_SHA256_THUMBPRINT = "x5t#S256";
    public static final java.lang.String X509_URL = "x5u";

    java.lang.String getAlgorithm();

    java.lang.String getKeyId();

    T setAlgorithm(java.lang.String str);

    T setKeyId(java.lang.String str);
}
