package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
class ExceptionPropagatingDecoder<T, R> implements io.jsonwebtoken.io.Decoder<T, R> {
    private final io.jsonwebtoken.io.Decoder<T, R> decoder;

    ExceptionPropagatingDecoder(io.jsonwebtoken.io.Decoder<T, R> decoder) {
        io.jsonwebtoken.lang.Assert.notNull(decoder, "Decoder cannot be null.");
        this.decoder = decoder;
    }

    @Override // io.jsonwebtoken.io.Decoder
    public R decode(T t9) throws io.jsonwebtoken.io.DecodingException {
        io.jsonwebtoken.lang.Assert.notNull(t9, "Decode argument cannot be null.");
        try {
            return this.decoder.decode(t9);
        } catch (io.jsonwebtoken.io.DecodingException e9) {
            throw e9;
        } catch (java.lang.Exception e10) {
            throw new io.jsonwebtoken.io.DecodingException("Unable to decode input: " + e10.getMessage(), e10);
        }
    }
}
