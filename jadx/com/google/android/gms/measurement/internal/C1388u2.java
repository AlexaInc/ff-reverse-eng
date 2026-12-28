package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.measurement.internal.u2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1388u2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f16613a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16614b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16615c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f16616d;

    public C1388u2(String str, String str2, Bundle bundle, long j5) {
        this.f16613a = str;
        this.f16614b = str2;
        this.f16616d = bundle;
        this.f16615c = j5;
    }

    public static C1388u2 b(zzbh zzbhVar) {
        return new C1388u2(zzbhVar.f16719a, zzbhVar.f16721c, zzbhVar.f16720b.J2(), zzbhVar.f16722d);
    }

    public final zzbh a() {
        return new zzbh(this.f16613a, new zzbf(new Bundle(this.f16616d)), this.f16614b, this.f16615c);
    }

    public final String toString() {
        return "origin=" + this.f16614b + ",name=" + this.f16613a + ",params=" + this.f16616d.toString();
    }
}
