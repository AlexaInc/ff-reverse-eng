package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.measurement.internal.C1354p2;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.google.android.gms.measurement.internal.p2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1354p2 {

    /* renamed from: d, reason: collision with root package name */
    private static C1354p2 f16528d;

    /* renamed from: a, reason: collision with root package name */
    private final X2 f16529a;

    /* renamed from: b, reason: collision with root package name */
    private final z3.o f16530b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicLong f16531c = new AtomicLong(-1);

    private C1354p2(Context context, X2 x22) {
        this.f16530b = z3.n.b(context, z3.p.a().b("measurement:api").a());
        this.f16529a = x22;
    }

    static C1354p2 a(X2 x22) {
        if (f16528d == null) {
            f16528d = new C1354p2(x22.c(), x22);
        }
        return f16528d;
    }

    public final synchronized void c(int i5, int i6, long j5, long j6, int i7) {
        final long c5 = this.f16529a.d().c();
        AtomicLong atomicLong = this.f16531c;
        if (atomicLong.get() != -1 && c5 - atomicLong.get() <= 1800000) {
            return;
        }
        this.f16530b.b(new TelemetryData(0, Arrays.asList(new MethodInvocation(36301, i6, 0, j5, j6, null, null, 0, i7)))).addOnFailureListener(new OnFailureListener() { // from class: r4.o
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                C1354p2.this.f16531c.set(c5);
            }
        });
    }
}
