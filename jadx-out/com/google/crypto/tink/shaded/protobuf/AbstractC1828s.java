package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC1828s {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.AbstractC1827q f21716a = new com.google.crypto.tink.shaded.protobuf.r();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.AbstractC1827q f21717b = c();

    static com.google.crypto.tink.shaded.protobuf.AbstractC1827q a() {
        com.google.crypto.tink.shaded.protobuf.AbstractC1827q abstractC1827q = f21717b;
        if (abstractC1827q != null) {
            return abstractC1827q;
        }
        throw new java.lang.IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static com.google.crypto.tink.shaded.protobuf.AbstractC1827q b() {
        return f21716a;
    }

    private static com.google.crypto.tink.shaded.protobuf.AbstractC1827q c() {
        try {
            return (com.google.crypto.tink.shaded.protobuf.AbstractC1827q) java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
