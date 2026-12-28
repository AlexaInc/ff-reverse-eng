package com.google.android.gms.measurement.internal;

import android.util.Log;

/* renamed from: com.google.android.gms.measurement.internal.q2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1361q2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f16544a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16545b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f16546c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ Object f16547d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Object f16548e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ C1381t2 f16549f;

    RunnableC1361q2(C1381t2 c1381t2, int i5, String str, Object obj, Object obj2, Object obj3) {
        this.f16544a = i5;
        this.f16545b = str;
        this.f16546c = obj;
        this.f16547d = obj2;
        this.f16548e = obj3;
        this.f16549f = c1381t2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c5;
        long j5;
        char c6;
        long j6;
        C1381t2 c1381t2 = this.f16549f;
        G2 H5 = c1381t2.f16617a.H();
        if (!H5.n()) {
            Log.println(6, c1381t2.D(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        c5 = c1381t2.f16592c;
        if (c5 == 0) {
            X2 x22 = c1381t2.f16617a;
            if (x22.B().l()) {
                x22.a();
                c1381t2.f16592c = 'C';
            } else {
                x22.a();
                c1381t2.f16592c = 'c';
            }
        }
        j5 = c1381t2.f16593d;
        if (j5 < 0) {
            c1381t2.f16617a.B().B();
            c1381t2.f16593d = 119002L;
        }
        char charAt = "01VDIWEA?".charAt(this.f16544a);
        c6 = c1381t2.f16592c;
        j6 = c1381t2.f16593d;
        String str = this.f16545b;
        String str2 = "2" + charAt + c6 + j6 + ":" + C1381t2.A(true, str, this.f16546c, this.f16547d, this.f16548e);
        if (str2.length() > 1024) {
            str2 = str.substring(0, 1024);
        }
        E2 e22 = H5.f15797f;
        if (e22 != null) {
            e22.b(str2, 1L);
        }
    }
}
