package io.jsonwebtoken.impl.crypto;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DefaultJwtSignatureValidator implements io.jsonwebtoken.impl.crypto.JwtSignatureValidator {
    private static final java.nio.charset.Charset US_ASCII = java.nio.charset.Charset.forName("US-ASCII");
    private final io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> base64UrlDecoder;
    private final io.jsonwebtoken.impl.crypto.SignatureValidator signatureValidator;

    @java.lang.Deprecated
    public DefaultJwtSignatureValidator(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        this(io.jsonwebtoken.impl.crypto.DefaultSignatureValidatorFactory.INSTANCE, signatureAlgorithm, key, io.jsonwebtoken.io.Decoders.BASE64URL);
    }

    @Override // io.jsonwebtoken.impl.crypto.JwtSignatureValidator
    public boolean isValid(java.lang.String str, java.lang.String str2) {
        return this.signatureValidator.isValid(str.getBytes(US_ASCII), this.base64UrlDecoder.decode(str2));
    }

    public DefaultJwtSignatureValidator(io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key, io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> decoder) {
        this(io.jsonwebtoken.impl.crypto.DefaultSignatureValidatorFactory.INSTANCE, signatureAlgorithm, key, decoder);
    }

    @java.lang.Deprecated
    public DefaultJwtSignatureValidator(io.jsonwebtoken.impl.crypto.SignatureValidatorFactory signatureValidatorFactory, io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key) {
        this(signatureValidatorFactory, signatureAlgorithm, key, io.jsonwebtoken.io.Decoders.BASE64URL);
    }

    public DefaultJwtSignatureValidator(io.jsonwebtoken.impl.crypto.SignatureValidatorFactory signatureValidatorFactory, io.jsonwebtoken.SignatureAlgorithm signatureAlgorithm, java.security.Key key, io.jsonwebtoken.io.Decoder<java.lang.String, byte[]> decoder) {
        io.jsonwebtoken.lang.Assert.notNull(signatureValidatorFactory, "SignerFactory argument cannot be null.");
        io.jsonwebtoken.lang.Assert.notNull(decoder, "Base64Url decoder argument cannot be null.");
        this.signatureValidator = signatureValidatorFactory.createSignatureValidator(signatureAlgorithm, key);
        this.base64UrlDecoder = decoder;
    }
}
