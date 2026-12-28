package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S2 extends FutureTask implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    private final long f15927a;

    /* renamed from: b, reason: collision with root package name */
    final boolean f15928b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15929c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ U2 f15930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S2(U2 u22, Runnable runnable, boolean z5, String str) {
        super(runnable, null);
        AtomicLong atomicLong;
        this.f15930d = u22;
        AbstractC2546k.l(str);
        atomicLong = U2.f15955l;
        long andIncrement = atomicLong.getAndIncrement();
        this.f15927a = andIncrement;
        this.f15929c = str;
        this.f15928b = z5;
        if (andIncrement == Long.MAX_VALUE) {
            u22.f16617a.b().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        S2 s22 = (S2) obj;
        boolean z5 = s22.f15928b;
        boolean z6 = this.f15928b;
        if (z6 != z5) {
            return !z6 ? 1 : -1;
        }
        long j5 = this.f15927a;
        long j6 = s22.f15927a;
        if (j5 < j6) {
            return -1;
        }
        if (j5 > j6) {
            return 1;
        }
        this.f15930d.f16617a.b().t().b("Two tasks share the same index. index", Long.valueOf(j5));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f15930d.f16617a.b().r().b(this.f15929c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S2(U2 u22, Callable callable, boolean z5, String str) {
        super(callable);
        AtomicLong atomicLong;
        this.f15930d = u22;
        AbstractC2546k.l("Task exception on worker thread");
        atomicLong = U2.f15955l;
        long andIncrement = atomicLong.getAndIncrement();
        this.f15927a = andIncrement;
        this.f15929c = "Task exception on worker thread";
        this.f15928b = z5;
        if (andIncrement == Long.MAX_VALUE) {
            u22.f16617a.b().r().a("Tasks index overflow");
        }
    }
}
