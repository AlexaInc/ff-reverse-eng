package io.jsonwebtoken.impl.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class UnavailableImplementationException extends java.lang.RuntimeException {
    private static final java.lang.String DEFAULT_NOT_FOUND_MESSAGE = "Unable to find an implementation for %s using java.util.ServiceLoader. Ensure you include a backing implementation .jar in the classpath, for example jjwt-impl.jar, or your own .jar for custom implementations.";

    UnavailableImplementationException(java.lang.Class cls) {
        super(java.lang.String.format(DEFAULT_NOT_FOUND_MESSAGE, cls));
    }
}
