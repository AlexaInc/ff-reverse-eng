package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MacValidator implements io.jsonwebtoken.impl.crypto.SignatureValidator {
    private final io.jsonwebtoken.impl.crypto.MacSigner signer;

    public MacValidator(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        this.signer = new io.jsonwebtoken.impl.crypto.MacSigner(signatureAlgorithm, key);
    }

    @Override // io.jsonwebtoken.impl.crypto.SignatureValidator
    public boolean isValid(byte[] bArr, byte[] bArr2) {
        return java.security.MessageDigest.isEqual(this.signer.sign(bArr), bArr2);
    }
}
