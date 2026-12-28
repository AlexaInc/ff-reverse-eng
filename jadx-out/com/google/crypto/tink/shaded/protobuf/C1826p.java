package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C1826p {

    /* renamed from: b, reason: collision with root package name */
    private static boolean f21670b = true;

    /* renamed from: c, reason: collision with root package name */
    private static volatile com.google.crypto.tink.shaded.protobuf.C1826p f21671c;

    /* renamed from: d, reason: collision with root package name */
    static final com.google.crypto.tink.shaded.protobuf.C1826p f21672d = new com.google.crypto.tink.shaded.protobuf.C1826p(true);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f21673a = java.util.Collections.EMPTY_MAP;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.p$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Object f21674a;

        /* renamed from: b, reason: collision with root package name */
        private final int f21675b;

        a(java.lang.Object obj, int i9) {
            this.f21674a = obj;
            this.f21675b = i9;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.C1826p.a)) {
                return false;
            }
            com.google.crypto.tink.shaded.protobuf.C1826p.a aVar = (com.google.crypto.tink.shaded.protobuf.C1826p.a) obj;
            return this.f21674a == aVar.f21674a && this.f21675b == aVar.f21675b;
        }

        public int hashCode() {
            return (java.lang.System.identityHashCode(this.f21674a) * 65535) + this.f21675b;
        }
    }

    C1826p(boolean z9) {
    }

    public static com.google.crypto.tink.shaded.protobuf.C1826p b() {
        com.google.crypto.tink.shaded.protobuf.C1826p c1826p;
        com.google.crypto.tink.shaded.protobuf.C1826p c1826p2 = f21671c;
        if (c1826p2 != null) {
            return c1826p2;
        }
        synchronized (com.google.crypto.tink.shaded.protobuf.C1826p.class) {
            try {
                c1826p = f21671c;
                if (c1826p == null) {
                    c1826p = f21670b ? com.google.crypto.tink.shaded.protobuf.AbstractC1825o.a() : f21672d;
                    f21671c = c1826p;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c1826p;
    }

    public com.google.crypto.tink.shaded.protobuf.AbstractC1833x.c a(com.google.crypto.tink.shaded.protobuf.O o9, int i9) {
        android.support.v4.media.session.b.a(this.f21673a.get(new com.google.crypto.tink.shaded.protobuf.C1826p.a(o9, i9)));
        return null;
    }
}
