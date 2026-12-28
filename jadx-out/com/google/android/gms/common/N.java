package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
final class N {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15754a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15755b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f15756c;

    /* synthetic */ N(java.lang.String str, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, byte[] bArr) {
        this.f15754a = str;
        this.f15755b = z9;
        this.f15756c = z12;
    }

    final boolean a() {
        return this.f15756c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [P3.a, android.os.IBinder] */
    final com.google.android.gms.common.zzp b(android.content.Context context) {
        return new com.google.android.gms.common.zzp(this.f15754a, this.f15755b, false, P3.b.M1(context), false, true, false);
    }
}
