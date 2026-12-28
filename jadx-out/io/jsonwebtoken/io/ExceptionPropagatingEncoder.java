package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
class ExceptionPropagatingEncoder<T, R> implements io.jsonwebtoken.io.Encoder<T, R> {
    private final io.jsonwebtoken.io.Encoder<T, R> encoder;

    ExceptionPropagatingEncoder(io.jsonwebtoken.io.Encoder<T, R> encoder) {
        io.jsonwebtoken.lang.Assert.notNull(encoder, "Encoder cannot be null.");
        this.encoder = encoder;
    }

    @Override // io.jsonwebtoken.io.Encoder
    public R encode(T t9) throws io.jsonwebtoken.io.EncodingException {
        io.jsonwebtoken.lang.Assert.notNull(t9, "Encode argument cannot be null.");
        try {
            return this.encoder.encode(t9);
        } catch (io.jsonwebtoken.io.EncodingException e9) {
            throw e9;
        } catch (java.lang.Exception e10) {
            throw new io.jsonwebtoken.io.EncodingException("Unable to encode input: " + e10.getMessage(), e10);
        }
    }
}
