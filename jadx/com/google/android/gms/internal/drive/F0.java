package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.T0;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class F0 implements o2 {

    /* renamed from: a, reason: collision with root package name */
    private final D0 f13746a;

    private F0(D0 d02) {
        D0 d03 = (D0) U0.d(d02, "output");
        this.f13746a = d03;
        d03.f13737a = this;
    }

    public static F0 P(D0 d02) {
        F0 f02 = d02.f13737a;
        return f02 != null ? f02 : new F0(d02);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void A(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.R(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.v0(((Long) list.get(i8)).longValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.r0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void B(int i5, Object obj, C1 c12) {
        D0 d02 = this.f13746a;
        d02.F(i5, 3);
        c12.b((InterfaceC0878q1) obj, d02.f13737a);
        d02.F(i5, 4);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void C(int i5, int i6) {
        this.f13746a.e0(i5, i6);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void D(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.g(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.t0(((Long) list.get(i8)).longValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.n0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void E(int i5, AbstractC0874p0 abstractC0874p0) {
        this.f13746a.h(i5, abstractC0874p0);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void F(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.c0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.r(((Integer) list.get(i8)).intValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.A0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void G(int i5, List list, C1 c12) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            H(i5, list.get(i6), c12);
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void H(int i5, Object obj, C1 c12) {
        this.f13746a.j(i5, (InterfaceC0878q1) obj, c12);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void I(int i5, List list) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            this.f13746a.h(i5, (AbstractC0874p0) list.get(i6));
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void J(int i5, int i6) {
        this.f13746a.a0(i5, i6);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void K(int i5, List list, C1 c12) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            B(i5, list.get(i6), c12);
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void L(int i5, int i6) {
        this.f13746a.e0(i5, i6);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void M(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.f(i5, ((Float) list.get(i6)).floatValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.y(((Float) list.get(i8)).floatValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.d(((Float) list.get(i6)).floatValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void N(int i5, int i6) {
        this.f13746a.c0(i5, i6);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void O(int i5, List list) {
        int i6 = 0;
        if (!(list instanceof InterfaceC0833b1)) {
            while (i6 < list.size()) {
                this.f13746a.k(i5, (String) list.get(i6));
                i6++;
            }
            return;
        }
        InterfaceC0833b1 interfaceC0833b1 = (InterfaceC0833b1) list;
        while (i6 < list.size()) {
            Object V12 = interfaceC0833b1.V1(i6);
            if (V12 instanceof String) {
                this.f13746a.k(i5, (String) V12);
            } else {
                this.f13746a.h(i5, (AbstractC0874p0) V12);
            }
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void a(int i5, boolean z5) {
        this.f13746a.I(i5, z5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void b(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.g(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.s0(((Long) list.get(i8)).longValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.n0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void c(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.R(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.w0(((Long) list.get(i8)).longValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.r0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void d(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.a0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.q(((Integer) list.get(i8)).intValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.z0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void e(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.G(i5, ((Long) list.get(i6)).longValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.u0(((Long) list.get(i8)).longValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.q0(((Long) list.get(i6)).longValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void f(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.e(i5, ((Double) list.get(i6)).doubleValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.x(((Double) list.get(i8)).doubleValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.c(((Double) list.get(i6)).doubleValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void g(int i5, long j5) {
        this.f13746a.R(i5, j5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void h(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.I(i5, ((Boolean) list.get(i6)).booleanValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.Z(((Boolean) list.get(i8)).booleanValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.S(((Boolean) list.get(i6)).booleanValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void i(int i5, long j5) {
        this.f13746a.G(i5, j5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void j(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.Q(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.p(((Integer) list.get(i8)).intValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.y0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void k(int i5) {
        this.f13746a.F(i5, 4);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void l(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.Q(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.u(((Integer) list.get(i8)).intValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.y0(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void m(int i5, int i6) {
        this.f13746a.Q(i5, i6);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void n(int i5, long j5) {
        this.f13746a.R(i5, j5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void o(int i5, Object obj) {
        if (obj instanceof AbstractC0874p0) {
            this.f13746a.H(i5, (AbstractC0874p0) obj);
        } else {
            this.f13746a.i(i5, (InterfaceC0878q1) obj);
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void p(int i5, AbstractC0860k1 abstractC0860k1, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f13746a.F(i5, 2);
            this.f13746a.z0(AbstractC0857j1.a(abstractC0860k1, entry.getKey(), entry.getValue()));
            AbstractC0857j1.b(this.f13746a, abstractC0860k1, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void q(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.e0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.s(((Integer) list.get(i8)).intValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.n(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void r(int i5, long j5) {
        this.f13746a.g(i5, j5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void s(int i5, String str) {
        this.f13746a.k(i5, str);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final int t() {
        return T0.c.f13908l;
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void u(int i5, List list, boolean z5) {
        int i6 = 0;
        if (!z5) {
            while (i6 < list.size()) {
                this.f13746a.e0(i5, ((Integer) list.get(i6)).intValue());
                i6++;
            }
            return;
        }
        this.f13746a.F(i5, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            i7 += D0.t(((Integer) list.get(i8)).intValue());
        }
        this.f13746a.z0(i7);
        while (i6 < list.size()) {
            this.f13746a.n(((Integer) list.get(i6)).intValue());
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void v(int i5, long j5) {
        this.f13746a.g(i5, j5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void w(int i5) {
        this.f13746a.F(i5, 3);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void x(int i5, double d5) {
        this.f13746a.e(i5, d5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void y(int i5, float f5) {
        this.f13746a.f(i5, f5);
    }

    @Override // com.google.android.gms.internal.drive.o2
    public final void z(int i5, int i6) {
        this.f13746a.Q(i5, i6);
    }
}
