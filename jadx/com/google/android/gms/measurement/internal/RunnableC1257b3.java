package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.b3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1257b3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16125a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16126b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16127c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f16128d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ BinderC1382t3 f16129e;

    RunnableC1257b3(BinderC1382t3 binderC1382t3, String str, String str2, String str3, long j5) {
        this.f16125a = str;
        this.f16126b = str2;
        this.f16127c = str3;
        this.f16128d = j5;
        this.f16129e = binderC1382t3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W5 w5;
        W5 w52;
        String str = this.f16125a;
        if (str == null) {
            BinderC1382t3 binderC1382t3 = this.f16129e;
            String str2 = this.f16126b;
            w52 = binderC1382t3.f16604g;
            w52.i0(str2, null);
            return;
        }
        C1397v4 c1397v4 = new C1397v4(this.f16127c, str, this.f16128d);
        BinderC1382t3 binderC1382t32 = this.f16129e;
        String str3 = this.f16126b;
        w5 = binderC1382t32.f16604g;
        w5.i0(str3, c1397v4);
    }
}
