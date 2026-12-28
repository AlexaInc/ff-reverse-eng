package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.g f21459b = new com.google.crypto.tink.internal.g();

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.g.b f21460c = new com.google.crypto.tink.internal.g.b();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f21461a = new java.util.concurrent.atomic.AtomicReference();

    private static class b implements j5.InterfaceC2364b {
        private b() {
        }

        @Override // j5.InterfaceC2364b
        public j5.InterfaceC2364b.a a(j5.C2365c c2365c, java.lang.String str, java.lang.String str2) {
            return com.google.crypto.tink.internal.f.f21457a;
        }
    }

    public static com.google.crypto.tink.internal.g b() {
        return f21459b;
    }

    public j5.InterfaceC2364b a() {
        j5.InterfaceC2364b interfaceC2364b = (j5.InterfaceC2364b) this.f21461a.get();
        return interfaceC2364b == null ? f21460c : interfaceC2364b;
    }
}
