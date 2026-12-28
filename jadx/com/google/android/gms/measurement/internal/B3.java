package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdh;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B3 {

    /* renamed from: a, reason: collision with root package name */
    final Context f15729a;

    /* renamed from: b, reason: collision with root package name */
    String f15730b;

    /* renamed from: c, reason: collision with root package name */
    String f15731c;

    /* renamed from: d, reason: collision with root package name */
    String f15732d;

    /* renamed from: e, reason: collision with root package name */
    Boolean f15733e;

    /* renamed from: f, reason: collision with root package name */
    long f15734f;

    /* renamed from: g, reason: collision with root package name */
    zzdh f15735g;

    /* renamed from: h, reason: collision with root package name */
    boolean f15736h;

    /* renamed from: i, reason: collision with root package name */
    final Long f15737i;

    /* renamed from: j, reason: collision with root package name */
    String f15738j;

    public B3(Context context, zzdh zzdhVar, Long l5) {
        this.f15736h = true;
        AbstractC2546k.l(context);
        Context applicationContext = context.getApplicationContext();
        AbstractC2546k.l(applicationContext);
        this.f15729a = applicationContext;
        this.f15737i = l5;
        if (zzdhVar != null) {
            this.f15735g = zzdhVar;
            this.f15730b = zzdhVar.f14956f;
            this.f15731c = zzdhVar.f14955e;
            this.f15732d = zzdhVar.f14954d;
            this.f15736h = zzdhVar.f14953c;
            this.f15734f = zzdhVar.f14952b;
            this.f15738j = zzdhVar.f14958h;
            Bundle bundle = zzdhVar.f14957g;
            if (bundle != null) {
                this.f15733e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
