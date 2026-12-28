package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface Decoder<T, R> {
    R decode(T t9) throws io.jsonwebtoken.io.DecodingException;
}
