package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface SignatureValidatorFactory {
    io.jsonwebtoken.impl.crypto.SignatureValidator createSignatureValidator(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key);
}
