package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1502d0 {

    /* renamed from: b, reason: collision with root package name */
    static final com.google.android.gms.internal.play_billing.C1502d0 f18538b = new com.google.android.gms.internal.play_billing.C1502d0(new com.google.android.gms.internal.play_billing.C1502d0.a("Failure occurred while trying to finish a future."));

    /* renamed from: c, reason: collision with root package name */
    static final com.google.android.gms.internal.play_billing.C1502d0 f18539c = new com.google.android.gms.internal.play_billing.C1502d0(new com.google.android.gms.internal.play_billing.C1502d0.b("Failure.exception is unexpectedly null."));

    /* renamed from: a, reason: collision with root package name */
    final java.lang.Throwable f18540a;

    /* renamed from: com.google.android.gms.internal.play_billing.d0$a */
    class a extends java.lang.Throwable {
        a(java.lang.String str) {
            super("Failure occurred while trying to finish a future.");
        }

        @Override // java.lang.Throwable
        public final java.lang.Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: com.google.android.gms.internal.play_billing.d0$b */
    class b extends java.lang.Throwable {
        b(java.lang.String str) {
            super("Failure.exception is unexpectedly null.");
        }

        @Override // java.lang.Throwable
        public final java.lang.Throwable fillInStackTrace() {
            return this;
        }
    }

    C1502d0(java.lang.Throwable th) {
        th.getClass();
        this.f18540a = th;
    }
}
