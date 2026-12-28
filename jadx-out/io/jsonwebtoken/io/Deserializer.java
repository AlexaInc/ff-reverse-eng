package io.jsonwebtoken.io;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface Deserializer<T> {
    T deserialize(byte[] bArr) throws io.jsonwebtoken.io.DeserializationException;
}
