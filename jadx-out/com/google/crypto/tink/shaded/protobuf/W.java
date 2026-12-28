package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class W {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.U f21554a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.U f21555b = new com.google.crypto.tink.shaded.protobuf.V();

    static com.google.crypto.tink.shaded.protobuf.U a() {
        return f21554a;
    }

    static com.google.crypto.tink.shaded.protobuf.U b() {
        return f21555b;
    }

    private static com.google.crypto.tink.shaded.protobuf.U c() {
        try {
            return (com.google.crypto.tink.shaded.protobuf.U) java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
