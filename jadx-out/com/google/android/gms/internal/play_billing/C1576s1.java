package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.s1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1576s1 implements com.google.android.gms.internal.play_billing.C2 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.AbstractC1572r1 f18657a;

    private C1576s1(com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1) {
        byte[] bArr = com.google.android.gms.internal.play_billing.L1.f18324b;
        this.f18657a = abstractC1572r1;
        abstractC1572r1.f18651a = this;
    }

    public static com.google.android.gms.internal.play_billing.C1576s1 K(com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1) {
        com.google.android.gms.internal.play_billing.C1576s1 c1576s1 = abstractC1572r1.f18651a;
        return c1576s1 != null ? c1576s1 : new com.google.android.gms.internal.play_billing.C1576s1(abstractC1572r1);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void A(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f18657a.l(i9, java.lang.Float.floatToRawIntBits(((java.lang.Float) list.get(i10)).floatValue()));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((java.lang.Float) list.get(i12)).getClass();
            i11 += 4;
        }
        abstractC1572r1.w(i11);
        while (i10 < list.size()) {
            abstractC1572r1.m(java.lang.Float.floatToRawIntBits(((java.lang.Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void B(int i9, int i10) {
        this.f18657a.v(i9, (i10 >> 31) ^ (i10 + i10));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void C(int i9, long j9) {
        this.f18657a.n(i9, j9);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void D(int i9, java.util.List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f18657a.t(i9, (java.lang.String) list.get(i10));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void E(int i9, long j9) {
        this.f18657a.x(i9, j9);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void F(int i9) {
        this.f18657a.u(i9, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void G(int i9) {
        this.f18657a.u(i9, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void H(int i9, java.lang.Object obj, com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2) {
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 3);
        interfaceC1544l2.h((com.google.android.gms.internal.play_billing.InterfaceC1494b2) obj, abstractC1572r1.f18651a);
        abstractC1572r1.u(i9, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void I(int i9, com.google.android.gms.internal.play_billing.AbstractC1538k1 abstractC1538k1) {
        this.f18657a.k(i9, abstractC1538k1);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void J(int i9, java.lang.Object obj, com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2) {
        this.f18657a.s(i9, (com.google.android.gms.internal.play_billing.InterfaceC1494b2) obj, interfaceC1544l2);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void a(int i9, boolean z9) {
        this.f18657a.j(i9, z9);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void b(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f18657a.j(i9, ((java.lang.Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((java.lang.Boolean) list.get(i12)).getClass();
            i11++;
        }
        abstractC1572r1.w(i11);
        while (i10 < list.size()) {
            abstractC1572r1.i(((java.lang.Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void c(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!(list instanceof com.google.android.gms.internal.play_billing.G1)) {
            if (!z9) {
                while (i10 < list.size()) {
                    this.f18657a.l(i9, ((java.lang.Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
            abstractC1572r1.u(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((java.lang.Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            abstractC1572r1.w(i11);
            while (i10 < list.size()) {
                abstractC1572r1.m(((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) list;
        if (!z9) {
            while (i10 < g12.size()) {
                this.f18657a.l(i9, g12.c(i10));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r12 = this.f18657a;
        abstractC1572r12.u(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g12.size(); i14++) {
            g12.c(i14);
            i13 += 4;
        }
        abstractC1572r12.w(i13);
        while (i10 < g12.size()) {
            abstractC1572r12.m(g12.c(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void d(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!(list instanceof com.google.android.gms.internal.play_billing.G1)) {
            if (!z9) {
                while (i10 < list.size()) {
                    this.f18657a.p(i9, ((java.lang.Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
            abstractC1572r1.u(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += com.google.android.gms.internal.play_billing.AbstractC1572r1.d(((java.lang.Integer) list.get(i12)).intValue());
            }
            abstractC1572r1.w(i11);
            while (i10 < list.size()) {
                abstractC1572r1.q(((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) list;
        if (!z9) {
            while (i10 < g12.size()) {
                this.f18657a.p(i9, g12.c(i10));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r12 = this.f18657a;
        abstractC1572r12.u(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g12.size(); i14++) {
            i13 += com.google.android.gms.internal.play_billing.AbstractC1572r1.d(g12.c(i14));
        }
        abstractC1572r12.w(i13);
        while (i10 < g12.size()) {
            abstractC1572r12.q(g12.c(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void e(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f18657a.n(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((java.lang.Long) list.get(i12)).getClass();
            i11 += 8;
        }
        abstractC1572r1.w(i11);
        while (i10 < list.size()) {
            abstractC1572r1.o(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void f(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f18657a.n(i9, java.lang.Double.doubleToRawLongBits(((java.lang.Double) list.get(i10)).doubleValue()));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((java.lang.Double) list.get(i12)).getClass();
            i11 += 8;
        }
        abstractC1572r1.w(i11);
        while (i10 < list.size()) {
            abstractC1572r1.o(java.lang.Double.doubleToRawLongBits(((java.lang.Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void g(int i9, java.util.List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f18657a.k(i9, (com.google.android.gms.internal.play_billing.AbstractC1538k1) list.get(i10));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void h(int i9, java.lang.String str) {
        this.f18657a.t(i9, str);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void i(int i9, int i10) {
        this.f18657a.v(i9, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void j(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!(list instanceof com.google.android.gms.internal.play_billing.G1)) {
            if (!z9) {
                while (i10 < list.size()) {
                    this.f18657a.l(i9, ((java.lang.Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
            abstractC1572r1.u(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((java.lang.Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            abstractC1572r1.w(i11);
            while (i10 < list.size()) {
                abstractC1572r1.m(((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) list;
        if (!z9) {
            while (i10 < g12.size()) {
                this.f18657a.l(i9, g12.c(i10));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r12 = this.f18657a;
        abstractC1572r12.u(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g12.size(); i14++) {
            g12.c(i14);
            i13 += 4;
        }
        abstractC1572r12.w(i13);
        while (i10 < g12.size()) {
            abstractC1572r12.m(g12.c(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void k(int i9, int i10) {
        this.f18657a.l(i9, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void l(int i9, long j9) {
        this.f18657a.x(i9, j9);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void m(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!(list instanceof com.google.android.gms.internal.play_billing.G1)) {
            if (!z9) {
                while (i10 < list.size()) {
                    this.f18657a.v(i9, ((java.lang.Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
            abstractC1572r1.u(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += com.google.android.gms.internal.play_billing.AbstractC1572r1.c(((java.lang.Integer) list.get(i12)).intValue());
            }
            abstractC1572r1.w(i11);
            while (i10 < list.size()) {
                abstractC1572r1.w(((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) list;
        if (!z9) {
            while (i10 < g12.size()) {
                this.f18657a.v(i9, g12.c(i10));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r12 = this.f18657a;
        abstractC1572r12.u(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g12.size(); i14++) {
            i13 += com.google.android.gms.internal.play_billing.AbstractC1572r1.c(g12.c(i14));
        }
        abstractC1572r12.w(i13);
        while (i10 < g12.size()) {
            abstractC1572r12.w(g12.c(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void n(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f18657a.n(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((java.lang.Long) list.get(i12)).getClass();
            i11 += 8;
        }
        abstractC1572r1.w(i11);
        while (i10 < list.size()) {
            abstractC1572r1.o(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void o(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!(list instanceof com.google.android.gms.internal.play_billing.G1)) {
            if (!z9) {
                while (i10 < list.size()) {
                    this.f18657a.p(i9, ((java.lang.Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
            abstractC1572r1.u(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += com.google.android.gms.internal.play_billing.AbstractC1572r1.d(((java.lang.Integer) list.get(i12)).intValue());
            }
            abstractC1572r1.w(i11);
            while (i10 < list.size()) {
                abstractC1572r1.q(((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) list;
        if (!z9) {
            while (i10 < g12.size()) {
                this.f18657a.p(i9, g12.c(i10));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r12 = this.f18657a;
        abstractC1572r12.u(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g12.size(); i14++) {
            i13 += com.google.android.gms.internal.play_billing.AbstractC1572r1.d(g12.c(i14));
        }
        abstractC1572r12.w(i13);
        while (i10 < g12.size()) {
            abstractC1572r12.q(g12.c(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void p(int i9, long j9) {
        this.f18657a.n(i9, j9);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void q(int i9, int i10) {
        this.f18657a.p(i9, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void r(int i9, int i10) {
        this.f18657a.p(i9, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void s(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!(list instanceof com.google.android.gms.internal.play_billing.G1)) {
            if (!z9) {
                while (i10 < list.size()) {
                    com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
                    int intValue = ((java.lang.Integer) list.get(i10)).intValue();
                    abstractC1572r1.v(i9, (intValue >> 31) ^ (intValue + intValue));
                    i10++;
                }
                return;
            }
            com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r12 = this.f18657a;
            abstractC1572r12.u(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int intValue2 = ((java.lang.Integer) list.get(i12)).intValue();
                i11 += com.google.android.gms.internal.play_billing.AbstractC1572r1.c((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            abstractC1572r12.w(i11);
            while (i10 < list.size()) {
                int intValue3 = ((java.lang.Integer) list.get(i10)).intValue();
                abstractC1572r12.w((intValue3 >> 31) ^ (intValue3 + intValue3));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) list;
        if (!z9) {
            while (i10 < g12.size()) {
                com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r13 = this.f18657a;
                int c9 = g12.c(i10);
                abstractC1572r13.v(i9, (c9 >> 31) ^ (c9 + c9));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r14 = this.f18657a;
        abstractC1572r14.u(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < g12.size(); i14++) {
            int c10 = g12.c(i14);
            i13 += com.google.android.gms.internal.play_billing.AbstractC1572r1.c((c10 >> 31) ^ (c10 + c10));
        }
        abstractC1572r14.w(i13);
        while (i10 < g12.size()) {
            int c11 = g12.c(i10);
            abstractC1572r14.w((c11 >> 31) ^ (c11 + c11));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void t(int i9, double d9) {
        this.f18657a.n(i9, java.lang.Double.doubleToRawLongBits(d9));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void u(int i9, long j9) {
        this.f18657a.x(i9, (j9 >> 63) ^ (j9 + j9));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void v(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f18657a.x(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.android.gms.internal.play_billing.AbstractC1572r1.d(((java.lang.Long) list.get(i12)).longValue());
        }
        abstractC1572r1.w(i11);
        while (i10 < list.size()) {
            abstractC1572r1.y(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void w(int i9, float f9) {
        this.f18657a.l(i9, java.lang.Float.floatToRawIntBits(f9));
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void x(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f18657a.x(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
        abstractC1572r1.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.android.gms.internal.play_billing.AbstractC1572r1.d(((java.lang.Long) list.get(i12)).longValue());
        }
        abstractC1572r1.w(i11);
        while (i10 < list.size()) {
            abstractC1572r1.y(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void y(int i9, int i10) {
        this.f18657a.l(i9, i10);
    }

    @Override // com.google.android.gms.internal.play_billing.C2
    public final void z(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r1 = this.f18657a;
                long longValue = ((java.lang.Long) list.get(i10)).longValue();
                abstractC1572r1.x(i9, (longValue >> 63) ^ (longValue + longValue));
                i10++;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.AbstractC1572r1 abstractC1572r12 = this.f18657a;
        abstractC1572r12.u(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long longValue2 = ((java.lang.Long) list.get(i12)).longValue();
            i11 += com.google.android.gms.internal.play_billing.AbstractC1572r1.d((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        abstractC1572r12.w(i11);
        while (i10 < list.size()) {
            long longValue3 = ((java.lang.Long) list.get(i10)).longValue();
            abstractC1572r12.y((longValue3 >> 63) ^ (longValue3 + longValue3));
            i10++;
        }
    }
}
