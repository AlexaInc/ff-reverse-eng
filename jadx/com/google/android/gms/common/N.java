package com.google.android.gms.common;

import android.content.Context;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N {

    /* renamed from: a, reason: collision with root package name */
    private final String f12671a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12672b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12673c;

    /* synthetic */ N(String str, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, byte[] bArr) {
        this.f12671a = str;
        this.f12672b = z5;
        this.f12673c = z8;
    }

    final boolean a() {
        return this.f12673c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [P3.a, android.os.IBinder] */
    final zzp b(Context context) {
        return new zzp(this.f12671a, this.f12672b, false, P3.b.M1(context), false, true, false);
    }
}
