package com.vk.id.captcha.web;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final android.content.Context f23124a;

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i f23125b;

    @kotlin.Metadata
    /* renamed from: com.vk.id.captcha.web.b$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements kotlin.jvm.functions.Function0<android.net.ConnectivityManager> {
        AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final android.net.ConnectivityManager invoke() {
            return (android.net.ConnectivityManager) com.vk.id.captcha.web.b.this.f23124a.getSystemService("connectivity");
        }
    }

    public b(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        this.f23124a = context;
        this.f23125b = s7.AbstractC3237j.a(new com.vk.id.captcha.web.b.AnonymousClass1());
    }

    private final android.net.ConnectivityManager b() {
        return (android.net.ConnectivityManager) this.f23125b.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
    
        r0 = r0.getActiveNetwork();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            r5 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 23
            r2 = 0
            r3 = 0
            r4 = 1
            if (r0 < r1) goto L53
            android.net.ConnectivityManager r0 = r5.b()
            if (r0 == 0) goto L75
            android.net.Network r0 = U0.i.a(r0)
            if (r0 == 0) goto L75
            android.net.ConnectivityManager r1 = r5.b()
            if (r1 == 0) goto L4c
            android.net.NetworkCapabilities r0 = r1.getNetworkCapabilities(r0)
            if (r0 == 0) goto L4c
            kotlin.jvm.internal.Intrinsics.c(r0)
            r1 = 12
            boolean r1 = r0.hasCapability(r1)
            if (r1 == 0) goto L47
            boolean r1 = r0.hasTransport(r4)
            if (r1 != 0) goto L48
            r1 = 4
            boolean r1 = r0.hasTransport(r1)
            if (r1 != 0) goto L48
            boolean r1 = r0.hasTransport(r3)
            if (r1 != 0) goto L48
            r1 = 3
            boolean r0 = r0.hasTransport(r1)
            if (r0 == 0) goto L47
            goto L48
        L47:
            r4 = 0
        L48:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
        L4c:
            if (r2 == 0) goto L75
            boolean r0 = r2.booleanValue()
            return r0
        L53:
            android.net.ConnectivityManager r0 = r5.b()
            if (r0 == 0) goto L5e
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()
            goto L5f
        L5e:
            r0 = r2
        L5f:
            if (r0 == 0) goto L75
            android.net.ConnectivityManager r0 = r5.b()
            if (r0 == 0) goto L6b
            android.net.NetworkInfo r2 = r0.getActiveNetworkInfo()
        L6b:
            kotlin.jvm.internal.Intrinsics.c(r2)
            boolean r0 = r2.isConnected()
            if (r0 == 0) goto L75
            return r4
        L75:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.captcha.web.b.a():boolean");
    }
}
