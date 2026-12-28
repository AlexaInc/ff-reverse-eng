package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1142d0 {

    /* renamed from: b, reason: collision with root package name */
    static final C1142d0 f15455b = new C1142d0(new a("Failure occurred while trying to finish a future."));

    /* renamed from: c, reason: collision with root package name */
    static final C1142d0 f15456c = new C1142d0(new b("Failure.exception is unexpectedly null."));

    /* renamed from: a, reason: collision with root package name */
    final Throwable f15457a;

    /* renamed from: com.google.android.gms.internal.play_billing.d0$a */
    class a extends Throwable {
        a(String str) {
            super("Failure occurred while trying to finish a future.");
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: com.google.android.gms.internal.play_billing.d0$b */
    class b extends Throwable {
        b(String str) {
            super("Failure.exception is unexpectedly null.");
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }

    C1142d0(Throwable th) {
        th.getClass();
        this.f15457a = th;
    }
}
