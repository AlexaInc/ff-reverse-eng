package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1420z {

    /* renamed from: a, reason: collision with root package name */
    final String f16687a;

    /* renamed from: b, reason: collision with root package name */
    final String f16688b;

    /* renamed from: c, reason: collision with root package name */
    final String f16689c;

    /* renamed from: d, reason: collision with root package name */
    final long f16690d;

    /* renamed from: e, reason: collision with root package name */
    final long f16691e;

    /* renamed from: f, reason: collision with root package name */
    final zzbf f16692f;

    C1420z(X2 x22, String str, String str2, String str3, long j5, long j6, Bundle bundle) {
        zzbf zzbfVar;
        AbstractC2546k.f(str2);
        AbstractC2546k.f(str3);
        this.f16687a = str2;
        this.f16688b = str3;
        this.f16689c = true == TextUtils.isEmpty(str) ? null : str;
        this.f16690d = j5;
        this.f16691e = j6;
        if (j6 != 0 && j6 > j5) {
            x22.b().w().b("Event created with reverse previous/current timestamps. appId", C1381t2.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbfVar = new zzbf(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    x22.b().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object r5 = x22.Q().r(next, bundle2.get(next));
                    if (r5 == null) {
                        x22.b().w().b("Param value can't be null", x22.F().e(next));
                        it.remove();
                    } else {
                        x22.Q().G(bundle2, next, r5);
                    }
                }
            }
            zzbfVar = new zzbf(bundle2);
        }
        this.f16692f = zzbfVar;
    }

    final C1420z a(X2 x22, long j5) {
        return new C1420z(x22, this.f16689c, this.f16687a, this.f16688b, this.f16690d, j5, this.f16692f);
    }

    public final String toString() {
        return "Event{appId='" + this.f16687a + "', name='" + this.f16688b + "', params=" + this.f16692f.toString() + "}";
    }

    private C1420z(X2 x22, String str, String str2, String str3, long j5, long j6, zzbf zzbfVar) {
        AbstractC2546k.f(str2);
        AbstractC2546k.f(str3);
        AbstractC2546k.l(zzbfVar);
        this.f16687a = str2;
        this.f16688b = str3;
        this.f16689c = true == TextUtils.isEmpty(str) ? null : str;
        this.f16690d = j5;
        this.f16691e = j6;
        if (j6 != 0 && j6 > j5) {
            x22.b().w().c("Event created with reverse previous/current timestamps. appId, name", C1381t2.z(str2), C1381t2.z(str3));
        }
        this.f16692f = zzbfVar;
    }
}
