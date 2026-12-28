package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultJwtSigner implements io.jsonwebtoken.impl.crypto.JwtSigner {
    private static final java.nio.charset.Charset US_ASCII = java.nio.charset.Charset.forName("US-ASCII");
    private final io.jsonwebtoken.io.Encoder<byte[], java.lang.String> base64UrlEncoder;
    private final io.jsonwebtoken.impl.crypto.Signer signer;

    @java.lang.Deprecated
    public DefaultJwtSigner(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        this(io.jsonwebtoken.impl.crypto.DefaultSignerFactory.INSTANCE, signatureAlgorithm, key, io.jsonwebtoken.io.Encoders.BASE64URL);
    }

    @Override // io.jsonwebtoken.impl.crypto.JwtSigner
    public java.lang.String sign(java.lang.String str) {
        return this.base64UrlEncoder.encode(this.signer.sign(str.getBytes(US_ASCII)));
    }

    public DefaultJwtSigner(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key, io.jsonwebtoken.io.Encoder<byte[], java.lang.String> encoder) {
        this(io.jsonwebtoken.impl.crypto.DefaultSignerFactory.INSTANCE, signatureAlgorithm, key, encoder);
    }

    @java.lang.Deprecated
    public DefaultJwtSigner(io.jsonwebtoken.impl.crypto.SignerFactory signerFactory, io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        this(signerFactory, signatureAlgorithm, key, io.jsonwebtoken.io.Encoders.BASE64URL);
    }

    public DefaultJwtSigner(io.jsonwebtoken.impl.crypto.SignerFactory signerFactory, io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key, io.jsonwebtoken.io.Encoder<byte[], java.lang.String> encoder) {
        io.jsonwebtoken.lang.Assert.notNull(signerFactory, "SignerFactory argument cannot be null.");
        io.jsonwebtoken.lang.Assert.notNull(encoder, "Base64Url Encoder cannot be null.");
        this.base64UrlEncoder = encoder;
        this.signer = signerFactory.createSigner(signatureAlgorithm, key);
    }
}
