package io.jsonwebtoken;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface CompressionCodec {
    byte[] compress(byte[] bArr) throws io.jsonwebtoken.CompressionException;

    byte[] decompress(byte[] bArr) throws io.jsonwebtoken.CompressionException;

    java.lang.String getAlgorithmName();
}
