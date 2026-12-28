package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class L {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.J f21528a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.J f21529b = new com.google.crypto.tink.shaded.protobuf.K();

    static com.google.crypto.tink.shaded.protobuf.J a() {
        return f21528a;
    }

    static com.google.crypto.tink.shaded.protobuf.J b() {
        return f21529b;
    }

    private static com.google.crypto.tink.shaded.protobuf.J c() {
        try {
            return (com.google.crypto.tink.shaded.protobuf.J) java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
