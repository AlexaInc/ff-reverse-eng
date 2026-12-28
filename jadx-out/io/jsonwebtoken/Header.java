package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface Header<T extends io.jsonwebtoken.Header<T>> extends java.util.Map<java.lang.String, java.lang.Object> {
    public static final java.lang.String COMPRESSION_ALGORITHM = "zip";
    public static final java.lang.String CONTENT_TYPE = "cty";

    @java.lang.Deprecated
    public static final java.lang.String DEPRECATED_COMPRESSION_ALGORITHM = "calg";
    public static final java.lang.String JWT_TYPE = "JWT";
    public static final java.lang.String TYPE = "typ";

    java.lang.String getCompressionAlgorithm();

    java.lang.String getContentType();

    java.lang.String getType();

    T setCompressionAlgorithm(java.lang.String str);

    T setContentType(java.lang.String str);

    T setType(java.lang.String str);
}
