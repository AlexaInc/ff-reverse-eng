package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC1825o {

    /* renamed from: a, reason: collision with root package name */
    static final java.lang.Class f21645a = c();

    public static com.google.crypto.tink.shaded.protobuf.C1826p a() {
        com.google.crypto.tink.shaded.protobuf.C1826p b9 = b("getEmptyRegistry");
        return b9 != null ? b9 : com.google.crypto.tink.shaded.protobuf.C1826p.f21672d;
    }

    private static final com.google.crypto.tink.shaded.protobuf.C1826p b(java.lang.String str) {
        java.lang.Class cls = f21645a;
        if (cls == null) {
            return null;
        }
        try {
            return (com.google.crypto.tink.shaded.protobuf.C1826p) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    static java.lang.Class c() {
        try {
            return java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        }
    }
}
