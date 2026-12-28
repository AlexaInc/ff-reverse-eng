package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final j5.InterfaceC2364b.a f21457a = new com.google.crypto.tink.internal.f.b(null);

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21458a;

        static {
            int[] iArr = new int[l5.z.values().length];
            f21458a = iArr;
            try {
                iArr[l5.z.ENABLED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f21458a[l5.z.DISABLED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f21458a[l5.z.DESTROYED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    private static class b implements j5.InterfaceC2364b.a {
        private b() {
        }

        @Override // j5.InterfaceC2364b.a
        public void a() {
        }

        @Override // j5.InterfaceC2364b.a
        public void b(int i9, long j9) {
        }

        /* synthetic */ b(com.google.crypto.tink.internal.f.a aVar) {
            this();
        }
    }

    public static j5.C2365c a(Z4.v vVar) {
        j5.C2365c.b a9 = j5.C2365c.a();
        a9.d(vVar.d());
        java.util.Iterator it = vVar.c().iterator();
        while (it.hasNext()) {
            for (Z4.v.c cVar : (java.util.List) it.next()) {
                a9.a(c(cVar.h()), cVar.d(), b(cVar.e()), cVar.f().name());
            }
        }
        if (vVar.e() != null) {
            a9.e(vVar.e().d());
        }
        try {
            return a9.b();
        } catch (java.security.GeneralSecurityException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    private static java.lang.String b(java.lang.String str) {
        return !str.startsWith("type.googleapis.com/google.crypto.") ? str : str.substring(34);
    }

    private static Z4.k c(l5.z zVar) {
        int i9 = com.google.crypto.tink.internal.f.a.f21458a[zVar.ordinal()];
        if (i9 == 1) {
            return Z4.k.f5971b;
        }
        if (i9 == 2) {
            return Z4.k.f5972c;
        }
        if (i9 == 3) {
            return Z4.k.f5973d;
        }
        throw new java.lang.IllegalStateException("Unknown key status");
    }
}
