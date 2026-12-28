package com.google.gson.internal;

/* renamed from: com.google.gson.internal.$Gson$Preconditions, reason: invalid class name */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C$Gson$Preconditions {
    private C$Gson$Preconditions() {
        throw new java.lang.UnsupportedOperationException();
    }

    public static void checkArgument(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException();
        }
    }

    @java.lang.Deprecated
    public static <T> T checkNotNull(T t9) {
        t9.getClass();
        return t9;
    }
}
