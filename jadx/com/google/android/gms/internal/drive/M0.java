package com.google.android.gms.internal.drive;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M0 {

    /* renamed from: d, reason: collision with root package name */
    private static final M0 f13809d = new M0(true);

    /* renamed from: b, reason: collision with root package name */
    private boolean f13811b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13812c = false;

    /* renamed from: a, reason: collision with root package name */
    final F1 f13810a = F1.h(16);

    private M0() {
    }

    static int d(i2 i2Var, int i5, Object obj) {
        int o5 = D0.o(i5);
        if (i2Var == i2.f14004l) {
            U0.h((InterfaceC0878q1) obj);
            o5 <<= 1;
        }
        return o5 + i(i2Var, obj);
    }

    private final void f(O0 o02, Object obj) {
        if (!o02.n()) {
            g(o02.p(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj2 = arrayList.get(i5);
                i5++;
                g(o02.p(), obj2);
            }
            obj = arrayList;
        }
        this.f13810a.put(o02, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r3 instanceof byte[]) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if ((r3 instanceof com.google.android.gms.internal.drive.InterfaceC0878q1) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void g(com.google.android.gms.internal.drive.i2 r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.drive.U0.a(r3)
            int[] r0 = com.google.android.gms.internal.drive.N0.f13816a
            com.google.android.gms.internal.drive.n2 r2 = r2.a()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L38;
                case 2: goto L35;
                case 3: goto L32;
                case 4: goto L2f;
                case 5: goto L2c;
                case 6: goto L29;
                case 7: goto L1d;
                case 8: goto L1a;
                case 9: goto L15;
                default: goto L14;
            }
        L14:
            goto L3b
        L15:
            boolean r2 = r3 instanceof com.google.android.gms.internal.drive.InterfaceC0878q1
            if (r2 != 0) goto L27
            goto L26
        L1a:
            boolean r1 = r3 instanceof java.lang.Integer
            goto L3b
        L1d:
            boolean r2 = r3 instanceof com.google.android.gms.internal.drive.AbstractC0874p0
            if (r2 != 0) goto L27
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L26
            goto L27
        L26:
            r0 = 0
        L27:
            r1 = r0
            goto L3b
        L29:
            boolean r0 = r3 instanceof java.lang.String
            goto L27
        L2c:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L27
        L2f:
            boolean r0 = r3 instanceof java.lang.Double
            goto L27
        L32:
            boolean r0 = r3 instanceof java.lang.Float
            goto L27
        L35:
            boolean r0 = r3 instanceof java.lang.Long
            goto L27
        L38:
            boolean r0 = r3 instanceof java.lang.Integer
            goto L27
        L3b:
            if (r1 == 0) goto L3e
            return
        L3e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.M0.g(com.google.android.gms.internal.drive.i2, java.lang.Object):void");
    }

    public static int h(O0 o02, Object obj) {
        i2 p5 = o02.p();
        int o5 = o02.o();
        if (!o02.n()) {
            return d(p5, o5, obj);
        }
        int i5 = 0;
        if (o02.i()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                i5 += i(p5, it.next());
            }
            return D0.o(o5) + i5 + D0.w(i5);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            i5 += d(p5, o5, it2.next());
        }
        return i5;
    }

    private static int i(i2 i2Var, Object obj) {
        switch (N0.f13817b[i2Var.ordinal()]) {
            case 1:
                return D0.x(((Double) obj).doubleValue());
            case 2:
                return D0.y(((Float) obj).floatValue());
            case 3:
                return D0.s0(((Long) obj).longValue());
            case 4:
                return D0.t0(((Long) obj).longValue());
            case 5:
                return D0.p(((Integer) obj).intValue());
            case 6:
                return D0.v0(((Long) obj).longValue());
            case 7:
                return D0.s(((Integer) obj).intValue());
            case 8:
                return D0.Z(((Boolean) obj).booleanValue());
            case 9:
                return D0.Y((InterfaceC0878q1) obj);
            case 10:
                return D0.N((InterfaceC0878q1) obj);
            case 11:
                return obj instanceof AbstractC0874p0 ? D0.D((AbstractC0874p0) obj) : D0.p0((String) obj);
            case 12:
                return obj instanceof AbstractC0874p0 ? D0.D((AbstractC0874p0) obj) : D0.O((byte[]) obj);
            case 13:
                return D0.q(((Integer) obj).intValue());
            case 14:
                return D0.t(((Integer) obj).intValue());
            case 15:
                return D0.w0(((Long) obj).longValue());
            case 16:
                return D0.r(((Integer) obj).intValue());
            case 17:
                return D0.u0(((Long) obj).longValue());
            case 18:
                return D0.u(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean j(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        throw null;
    }

    private final void l(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    private static int n(Map.Entry entry) {
        android.support.v4.media.session.b.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    final Iterator a() {
        return this.f13812c ? new Z0(this.f13810a.q().iterator()) : this.f13810a.q().iterator();
    }

    public final boolean b() {
        for (int i5 = 0; i5 < this.f13810a.o(); i5++) {
            if (!j(this.f13810a.i(i5))) {
                return false;
            }
        }
        Iterator it = this.f13810a.p().iterator();
        while (it.hasNext()) {
            if (!j((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator c() {
        return this.f13812c ? new Z0(this.f13810a.entrySet().iterator()) : this.f13810a.entrySet().iterator();
    }

    public final /* synthetic */ Object clone() {
        M0 m02 = new M0();
        for (int i5 = 0; i5 < this.f13810a.o(); i5++) {
            Map.Entry i6 = this.f13810a.i(i5);
            android.support.v4.media.session.b.a(i6.getKey());
            m02.f(null, i6.getValue());
        }
        for (Map.Entry entry : this.f13810a.p()) {
            android.support.v4.media.session.b.a(entry.getKey());
            m02.f(null, entry.getValue());
        }
        m02.f13812c = this.f13812c;
        return m02;
    }

    public final void e(M0 m02) {
        for (int i5 = 0; i5 < m02.f13810a.o(); i5++) {
            l(m02.f13810a.i(i5));
        }
        Iterator it = m02.f13810a.p().iterator();
        while (it.hasNext()) {
            l((Map.Entry) it.next());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof M0) {
            return this.f13810a.equals(((M0) obj).f13810a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13810a.hashCode();
    }

    public final void k() {
        if (this.f13811b) {
            return;
        }
        this.f13810a.l();
        this.f13811b = true;
    }

    public final int m() {
        int i5 = 0;
        for (int i6 = 0; i6 < this.f13810a.o(); i6++) {
            i5 += n(this.f13810a.i(i6));
        }
        Iterator it = this.f13810a.p().iterator();
        while (it.hasNext()) {
            i5 += n((Map.Entry) it.next());
        }
        return i5;
    }

    private M0(boolean z5) {
        k();
    }
}
