package com.google.android.gms.internal.play_billing;

import java.util.List;

/* renamed from: com.google.android.gms.internal.play_billing.s1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1216s1 implements C2 {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC1212r1 f15574a;

    private C1216s1(AbstractC1212r1 abstractC1212r1) {
        byte[] bArr = L1.f15241b;
        this.f15574a = abstractC1212r1;
        abstractC1212r1.f15568a = this;
    }

    public static C1216s1 K(AbstractC1212r1 abstractC1212r1) {
        C1216s1 c1216s1 = abstractC1212r1.f15568a;
        return c1216s1 != null ? c1216s1 : new C1216s1(abstractC1212r1);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void A(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f15574a.l(i5, Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Float) list.get(i8)).getClass();
            i7 += 4;
        }
        abstractC1212r1.w(i7);
        while (i6 < list.size()) {
            abstractC1212r1.m(Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void B(int i5, int i6) {
        this.f15574a.v(i5, (i6 >> 31) ^ (i6 + i6));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void C(int i5, long j5) {
        this.f15574a.n(i5, j5);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void D(int i5, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f15574a.t(i5, (String) list.get(i6));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void E(int i5, long j5) {
        this.f15574a.x(i5, j5);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void F(int i5) {
        this.f15574a.u(i5, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void G(int i5) {
        this.f15574a.u(i5, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void H(int i5, Object obj, InterfaceC1184l2 interfaceC1184l2) {
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 3);
        interfaceC1184l2.h((InterfaceC1134b2) obj, abstractC1212r1.f15568a);
        abstractC1212r1.u(i5, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void I(int i5, AbstractC1178k1 abstractC1178k1) {
        this.f15574a.k(i5, abstractC1178k1);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void J(int i5, Object obj, InterfaceC1184l2 interfaceC1184l2) {
        this.f15574a.s(i5, (InterfaceC1134b2) obj, interfaceC1184l2);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void a(int i5, boolean z5) {
        this.f15574a.j(i5, z5);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void b(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f15574a.j(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            i7++;
        }
        abstractC1212r1.w(i7);
        while (i6 < list.size()) {
            abstractC1212r1.i(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void c(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof G1)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f15574a.l(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            AbstractC1212r1 abstractC1212r1 = this.f15574a;
            abstractC1212r1.u(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            abstractC1212r1.w(i7);
            while (i6 < list.size()) {
                abstractC1212r1.m(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        G1 g12 = (G1) list;
        if (!z5) {
            while (i6 < g12.size()) {
                this.f15574a.l(i5, g12.c(i6));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r12 = this.f15574a;
        abstractC1212r12.u(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < g12.size(); i10++) {
            g12.c(i10);
            i9 += 4;
        }
        abstractC1212r12.w(i9);
        while (i6 < g12.size()) {
            abstractC1212r12.m(g12.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void d(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof G1)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f15574a.p(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            AbstractC1212r1 abstractC1212r1 = this.f15574a;
            abstractC1212r1.u(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC1212r1.d(((Integer) list.get(i8)).intValue());
            }
            abstractC1212r1.w(i7);
            while (i6 < list.size()) {
                abstractC1212r1.q(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        G1 g12 = (G1) list;
        if (!z5) {
            while (i6 < g12.size()) {
                this.f15574a.p(i5, g12.c(i6));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r12 = this.f15574a;
        abstractC1212r12.u(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < g12.size(); i10++) {
            i9 += AbstractC1212r1.d(g12.c(i10));
        }
        abstractC1212r12.w(i9);
        while (i6 < g12.size()) {
            abstractC1212r12.q(g12.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void e(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f15574a.n(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Long) list.get(i8)).getClass();
            i7 += 8;
        }
        abstractC1212r1.w(i7);
        while (i6 < list.size()) {
            abstractC1212r1.o(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void f(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f15574a.n(i5, Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Double) list.get(i8)).getClass();
            i7 += 8;
        }
        abstractC1212r1.w(i7);
        while (i6 < list.size()) {
            abstractC1212r1.o(Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void g(int i5, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f15574a.k(i5, (AbstractC1178k1) list.get(i6));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void h(int i5, String str) {
        this.f15574a.t(i5, str);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void i(int i5, int i6) {
        this.f15574a.v(i5, i6);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void j(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof G1)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f15574a.l(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            AbstractC1212r1 abstractC1212r1 = this.f15574a;
            abstractC1212r1.u(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            abstractC1212r1.w(i7);
            while (i6 < list.size()) {
                abstractC1212r1.m(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        G1 g12 = (G1) list;
        if (!z5) {
            while (i6 < g12.size()) {
                this.f15574a.l(i5, g12.c(i6));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r12 = this.f15574a;
        abstractC1212r12.u(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < g12.size(); i10++) {
            g12.c(i10);
            i9 += 4;
        }
        abstractC1212r12.w(i9);
        while (i6 < g12.size()) {
            abstractC1212r12.m(g12.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void k(int i5, int i6) {
        this.f15574a.l(i5, i6);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void l(int i5, long j5) {
        this.f15574a.x(i5, j5);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void m(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof G1)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f15574a.v(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            AbstractC1212r1 abstractC1212r1 = this.f15574a;
            abstractC1212r1.u(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC1212r1.c(((Integer) list.get(i8)).intValue());
            }
            abstractC1212r1.w(i7);
            while (i6 < list.size()) {
                abstractC1212r1.w(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        G1 g12 = (G1) list;
        if (!z5) {
            while (i6 < g12.size()) {
                this.f15574a.v(i5, g12.c(i6));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r12 = this.f15574a;
        abstractC1212r12.u(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < g12.size(); i10++) {
            i9 += AbstractC1212r1.c(g12.c(i10));
        }
        abstractC1212r12.w(i9);
        while (i6 < g12.size()) {
            abstractC1212r12.w(g12.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void n(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f15574a.n(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Long) list.get(i8)).getClass();
            i7 += 8;
        }
        abstractC1212r1.w(i7);
        while (i6 < list.size()) {
            abstractC1212r1.o(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void o(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof G1)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f15574a.p(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            AbstractC1212r1 abstractC1212r1 = this.f15574a;
            abstractC1212r1.u(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += AbstractC1212r1.d(((Integer) list.get(i8)).intValue());
            }
            abstractC1212r1.w(i7);
            while (i6 < list.size()) {
                abstractC1212r1.q(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        G1 g12 = (G1) list;
        if (!z5) {
            while (i6 < g12.size()) {
                this.f15574a.p(i5, g12.c(i6));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r12 = this.f15574a;
        abstractC1212r12.u(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < g12.size(); i10++) {
            i9 += AbstractC1212r1.d(g12.c(i10));
        }
        abstractC1212r12.w(i9);
        while (i6 < g12.size()) {
            abstractC1212r12.q(g12.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void p(int i5, long j5) {
        this.f15574a.n(i5, j5);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void q(int i5, int i6) {
        this.f15574a.p(i5, i6);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void r(int i5, int i6) {
        this.f15574a.p(i5, i6);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void s(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof G1)) {
            if (!z5) {
                while (i6 < list.size()) {
                    AbstractC1212r1 abstractC1212r1 = this.f15574a;
                    int intValue = ((Integer) list.get(i6)).intValue();
                    abstractC1212r1.v(i5, (intValue >> 31) ^ (intValue + intValue));
                    i6++;
                }
                return;
            }
            AbstractC1212r1 abstractC1212r12 = this.f15574a;
            abstractC1212r12.u(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                int intValue2 = ((Integer) list.get(i8)).intValue();
                i7 += AbstractC1212r1.c((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            abstractC1212r12.w(i7);
            while (i6 < list.size()) {
                int intValue3 = ((Integer) list.get(i6)).intValue();
                abstractC1212r12.w((intValue3 >> 31) ^ (intValue3 + intValue3));
                i6++;
            }
            return;
        }
        G1 g12 = (G1) list;
        if (!z5) {
            while (i6 < g12.size()) {
                AbstractC1212r1 abstractC1212r13 = this.f15574a;
                int c5 = g12.c(i6);
                abstractC1212r13.v(i5, (c5 >> 31) ^ (c5 + c5));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r14 = this.f15574a;
        abstractC1212r14.u(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < g12.size(); i10++) {
            int c6 = g12.c(i10);
            i9 += AbstractC1212r1.c((c6 >> 31) ^ (c6 + c6));
        }
        abstractC1212r14.w(i9);
        while (i6 < g12.size()) {
            int c7 = g12.c(i6);
            abstractC1212r14.w((c7 >> 31) ^ (c7 + c7));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void t(int i5, double d5) {
        this.f15574a.n(i5, Double.doubleToRawLongBits(d5));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void u(int i5, long j5) {
        this.f15574a.x(i5, (j5 >> 63) ^ (j5 + j5));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void v(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f15574a.x(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC1212r1.d(((Long) list.get(i8)).longValue());
        }
        abstractC1212r1.w(i7);
        while (i6 < list.size()) {
            abstractC1212r1.y(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void w(int i5, float f5) {
        this.f15574a.l(i5, Float.floatToRawIntBits(f5));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void x(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f15574a.x(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r1 = this.f15574a;
        abstractC1212r1.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += AbstractC1212r1.d(((Long) list.get(i8)).longValue());
        }
        abstractC1212r1.w(i7);
        while (i6 < list.size()) {
            abstractC1212r1.y(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void y(int i5, int i6) {
        this.f15574a.l(i5, i6);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void z(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                AbstractC1212r1 abstractC1212r1 = this.f15574a;
                long longValue = ((Long) list.get(i6)).longValue();
                abstractC1212r1.x(i5, (longValue >> 63) ^ (longValue + longValue));
                i6++;
            }
            return;
        }
        AbstractC1212r1 abstractC1212r12 = this.f15574a;
        abstractC1212r12.u(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            long longValue2 = ((Long) list.get(i8)).longValue();
            i7 += AbstractC1212r1.d((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        abstractC1212r12.w(i7);
        while (i6 < list.size()) {
            long longValue3 = ((Long) list.get(i6)).longValue();
            abstractC1212r12.y((longValue3 >> 63) ^ (longValue3 + longValue3));
            i6++;
        }
    }
}
