package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M4 implements Z5 {

    /* renamed from: a, reason: collision with root package name */
    private final L4 f14323a;

    private M4(L4 l42) {
        byte[] bArr = AbstractC0965g5.f14634b;
        this.f14323a = l42;
        l42.f14320a = this;
    }

    public static M4 K(L4 l42) {
        M4 m42 = l42.f14320a;
        return m42 != null ? m42 : new M4(l42);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void A(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f14323a.i(i5, Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
                i6++;
            }
            return;
        }
        L4 l42 = this.f14323a;
        l42.r(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Float) list.get(i8)).getClass();
            i7 += 4;
        }
        l42.t(i7);
        while (i6 < list.size()) {
            l42.j(Float.floatToRawIntBits(((Float) list.get(i6)).floatValue()));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void B(int i5, int i6) {
        this.f14323a.s(i5, (i6 >> 31) ^ (i6 + i6));
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void C(int i5, long j5) {
        this.f14323a.k(i5, j5);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void D(int i5, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f14323a.q(i5, (String) list.get(i6));
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void E(int i5, long j5) {
        this.f14323a.u(i5, j5);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void F(int i5) {
        this.f14323a.r(i5, 4);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void G(int i5) {
        this.f14323a.r(i5, 3);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void H(int i5, Object obj, I5 i52) {
        this.f14323a.p(i5, (InterfaceC1108x5) obj, i52);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void I(int i5, Object obj, I5 i52) {
        L4 l42 = this.f14323a;
        l42.r(i5, 3);
        i52.i((InterfaceC1108x5) obj, l42.f14320a);
        l42.r(i5, 4);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void J(int i5, E4 e42) {
        this.f14323a.h(i5, e42);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void a(int i5, boolean z5) {
        this.f14323a.g(i5, z5);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void b(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f14323a.g(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
            return;
        }
        L4 l42 = this.f14323a;
        l42.r(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Boolean) list.get(i8)).getClass();
            i7++;
        }
        l42.t(i7);
        while (i6 < list.size()) {
            l42.f(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void c(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C0911a5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.i(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.j(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        if (!z5) {
            while (i6 < c0911a5.size()) {
                this.f14323a.i(i5, c0911a5.c(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0911a5.size(); i10++) {
            c0911a5.c(i10);
            i9 += 4;
        }
        l43.t(i9);
        while (i6 < c0911a5.size()) {
            l43.j(c0911a5.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void d(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C0911a5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.m(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += L4.a(((Integer) list.get(i8)).intValue());
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.n(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        if (!z5) {
            while (i6 < c0911a5.size()) {
                this.f14323a.m(i5, c0911a5.c(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0911a5.size(); i10++) {
            i9 += L4.a(c0911a5.c(i10));
        }
        l43.t(i9);
        while (i6 < c0911a5.size()) {
            l43.n(c0911a5.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void e(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C1019m5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.k(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.l(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        if (!z5) {
            while (i6 < c1019m5.size()) {
                this.f14323a.k(i5, c1019m5.i(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1019m5.size(); i10++) {
            c1019m5.i(i10);
            i9 += 8;
        }
        l43.t(i9);
        while (i6 < c1019m5.size()) {
            l43.l(c1019m5.i(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void f(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f14323a.k(i5, Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
                i6++;
            }
            return;
        }
        L4 l42 = this.f14323a;
        l42.r(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((Double) list.get(i8)).getClass();
            i7 += 8;
        }
        l42.t(i7);
        while (i6 < list.size()) {
            l42.l(Double.doubleToRawLongBits(((Double) list.get(i6)).doubleValue()));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void g(int i5, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f14323a.h(i5, (E4) list.get(i6));
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void h(int i5, String str) {
        this.f14323a.q(i5, str);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void i(int i5, int i6) {
        this.f14323a.s(i5, i6);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void j(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C0911a5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.i(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.j(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        if (!z5) {
            while (i6 < c0911a5.size()) {
                this.f14323a.i(i5, c0911a5.c(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0911a5.size(); i10++) {
            c0911a5.c(i10);
            i9 += 4;
        }
        l43.t(i9);
        while (i6 < c0911a5.size()) {
            l43.j(c0911a5.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void k(int i5, int i6) {
        this.f14323a.i(i5, i6);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void l(int i5, long j5) {
        this.f14323a.u(i5, j5);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void m(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C0911a5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.s(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += L4.z(((Integer) list.get(i8)).intValue());
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.t(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        if (!z5) {
            while (i6 < c0911a5.size()) {
                this.f14323a.s(i5, c0911a5.c(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0911a5.size(); i10++) {
            i9 += L4.z(c0911a5.c(i10));
        }
        l43.t(i9);
        while (i6 < c0911a5.size()) {
            l43.t(c0911a5.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void n(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C1019m5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.k(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.l(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        if (!z5) {
            while (i6 < c1019m5.size()) {
                this.f14323a.k(i5, c1019m5.i(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1019m5.size(); i10++) {
            c1019m5.i(i10);
            i9 += 8;
        }
        l43.t(i9);
        while (i6 < c1019m5.size()) {
            l43.l(c1019m5.i(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void o(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C0911a5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.m(i5, ((Integer) list.get(i6)).intValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += L4.a(((Integer) list.get(i8)).intValue());
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.n(((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        if (!z5) {
            while (i6 < c0911a5.size()) {
                this.f14323a.m(i5, c0911a5.c(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0911a5.size(); i10++) {
            i9 += L4.a(c0911a5.c(i10));
        }
        l43.t(i9);
        while (i6 < c0911a5.size()) {
            l43.n(c0911a5.c(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void p(int i5, long j5) {
        this.f14323a.k(i5, j5);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void q(int i5, int i6) {
        this.f14323a.m(i5, i6);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void r(int i5, int i6) {
        this.f14323a.m(i5, i6);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void s(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C0911a5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    L4 l42 = this.f14323a;
                    int intValue = ((Integer) list.get(i6)).intValue();
                    l42.s(i5, (intValue >> 31) ^ (intValue + intValue));
                    i6++;
                }
                return;
            }
            L4 l43 = this.f14323a;
            l43.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                int intValue2 = ((Integer) list.get(i8)).intValue();
                i7 += L4.z((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            l43.t(i7);
            while (i6 < list.size()) {
                int intValue3 = ((Integer) list.get(i6)).intValue();
                l43.t((intValue3 >> 31) ^ (intValue3 + intValue3));
                i6++;
            }
            return;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        if (!z5) {
            while (i6 < c0911a5.size()) {
                L4 l44 = this.f14323a;
                int c5 = c0911a5.c(i6);
                l44.s(i5, (c5 >> 31) ^ (c5 + c5));
                i6++;
            }
            return;
        }
        L4 l45 = this.f14323a;
        l45.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c0911a5.size(); i10++) {
            int c6 = c0911a5.c(i10);
            i9 += L4.z((c6 >> 31) ^ (c6 + c6));
        }
        l45.t(i9);
        while (i6 < c0911a5.size()) {
            int c7 = c0911a5.c(i6);
            l45.t((c7 >> 31) ^ (c7 + c7));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void t(int i5, double d5) {
        this.f14323a.k(i5, Double.doubleToRawLongBits(d5));
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void u(int i5, long j5) {
        this.f14323a.u(i5, (j5 >> 63) ^ (j5 + j5));
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void v(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C1019m5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.u(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += L4.a(((Long) list.get(i8)).longValue());
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.v(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        if (!z5) {
            while (i6 < c1019m5.size()) {
                this.f14323a.u(i5, c1019m5.i(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1019m5.size(); i10++) {
            i9 += L4.a(c1019m5.i(i10));
        }
        l43.t(i9);
        while (i6 < c1019m5.size()) {
            l43.v(c1019m5.i(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void w(int i5, float f5) {
        this.f14323a.i(i5, Float.floatToRawIntBits(f5));
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void x(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C1019m5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    this.f14323a.u(i5, ((Long) list.get(i6)).longValue());
                    i6++;
                }
                return;
            }
            L4 l42 = this.f14323a;
            l42.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += L4.a(((Long) list.get(i8)).longValue());
            }
            l42.t(i7);
            while (i6 < list.size()) {
                l42.v(((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        if (!z5) {
            while (i6 < c1019m5.size()) {
                this.f14323a.u(i5, c1019m5.i(i6));
                i6++;
            }
            return;
        }
        L4 l43 = this.f14323a;
        l43.r(i5, 2);
        int i9 = 0;
        for (int i10 = 0; i10 < c1019m5.size(); i10++) {
            i9 += L4.a(c1019m5.i(i10));
        }
        l43.t(i9);
        while (i6 < c1019m5.size()) {
            l43.v(c1019m5.i(i6));
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void y(int i5, int i6) {
        this.f14323a.i(i5, i6);
    }

    @Override // com.google.android.gms.internal.measurement.Z5
    public final void z(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!(list instanceof C1019m5)) {
            if (!z5) {
                while (i6 < list.size()) {
                    L4 l42 = this.f14323a;
                    long longValue = ((Long) list.get(i6)).longValue();
                    l42.u(i5, (longValue >> 63) ^ (longValue + longValue));
                    i6++;
                }
                return;
            }
            L4 l43 = this.f14323a;
            l43.r(i5, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                long longValue2 = ((Long) list.get(i8)).longValue();
                i7 += L4.a((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            l43.t(i7);
            while (i6 < list.size()) {
                long longValue3 = ((Long) list.get(i6)).longValue();
                l43.v((longValue3 >> 63) ^ (longValue3 + longValue3));
                i6++;
            }
            return;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        if (!z5) {
            while (i6 < c1019m5.size()) {
                L4 l44 = this.f14323a;
                long i9 = c1019m5.i(i6);
                l44.u(i5, (i9 >> 63) ^ (i9 + i9));
                i6++;
            }
            return;
        }
        L4 l45 = this.f14323a;
        l45.r(i5, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < c1019m5.size(); i11++) {
            long i12 = c1019m5.i(i11);
            i10 += L4.a((i12 >> 63) ^ (i12 + i12));
        }
        l45.t(i10);
        while (i6 < c1019m5.size()) {
            long i13 = c1019m5.i(i6);
            l45.v((i13 >> 63) ^ (i13 + i13));
            i6++;
        }
    }
}
