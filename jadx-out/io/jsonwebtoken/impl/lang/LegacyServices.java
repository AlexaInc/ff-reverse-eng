package io.jsonwebtoken.impl.lang;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class LegacyServices {
    public static <T> T loadFirst(java.lang.Class<T> cls) {
        try {
            return (T) io.jsonwebtoken.impl.lang.Services.loadFirst(cls);
        } catch (io.jsonwebtoken.impl.lang.UnavailableImplementationException e9) {
            throw new io.jsonwebtoken.lang.UnknownClassException(e9.getMessage(), e9);
        }
    }
}
