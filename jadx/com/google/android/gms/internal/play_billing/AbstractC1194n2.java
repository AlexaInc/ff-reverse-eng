package com.google.android.gms.internal.play_billing;

import java.util.List;

/* renamed from: com.google.android.gms.internal.play_billing.n2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1194n2 {

    /* renamed from: a, reason: collision with root package name */
    private static final AbstractC1213r2 f15535a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f15536b = 0;

    static {
        int i5 = C1169i2.f15496d;
        f15535a = new C1221t2();
    }

    public static void A(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.A(i5, list, z5);
    }

    public static void B(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.o(i5, list, z5);
    }

    public static void C(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.x(i5, list, z5);
    }

    public static void D(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.j(i5, list, z5);
    }

    public static void E(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.n(i5, list, z5);
    }

    public static void a(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.s(i5, list, z5);
    }

    public static void b(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.z(i5, list, z5);
    }

    public static void c(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.m(i5, list, z5);
    }

    public static void d(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.v(i5, list, z5);
    }

    static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int f(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G1)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1212r1.d(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        G1 g12 = (G1) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC1212r1.d(g12.c(i5));
            i5++;
        }
        return i7;
    }

    static int g(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC1212r1.c(i5 << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC1212r1.c(i5 << 3) + 8);
    }

    static int j(List list) {
        return list.size() * 8;
    }

    static int k(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G1)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1212r1.d(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        G1 g12 = (G1) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC1212r1.d(g12.c(i5));
            i5++;
        }
        return i7;
    }

    static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC1212r1.d(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    static int m(int i5, Object obj, InterfaceC1184l2 interfaceC1184l2) {
        return AbstractC1212r1.c(i5 << 3) + AbstractC1212r1.a((InterfaceC1134b2) obj, interfaceC1184l2);
    }

    static int n(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G1)) {
            int i6 = 0;
            while (i5 < size) {
                int intValue = ((Integer) list.get(i5)).intValue();
                i6 += AbstractC1212r1.c((intValue >> 31) ^ (intValue + intValue));
                i5++;
            }
            return i6;
        }
        G1 g12 = (G1) list;
        int i7 = 0;
        while (i5 < size) {
            int c5 = g12.c(i5);
            i7 += AbstractC1212r1.c((c5 >> 31) ^ (c5 + c5));
            i5++;
        }
        return i7;
    }

    static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            long longValue = ((Long) list.get(i6)).longValue();
            i5 += AbstractC1212r1.d((longValue >> 63) ^ (longValue + longValue));
        }
        return i5;
    }

    static int p(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof G1)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += AbstractC1212r1.c(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        G1 g12 = (G1) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += AbstractC1212r1.c(g12.c(i5));
            i5++;
        }
        return i7;
    }

    static int q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC1212r1.d(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    public static AbstractC1213r2 r() {
        return f15535a;
    }

    static Object s(Object obj, int i5, int i6, Object obj2, AbstractC1213r2 abstractC1213r2) {
        if (obj2 == null) {
            obj2 = abstractC1213r2.a(obj);
        }
        ((C1217s2) obj2).j(i5 << 3, Long.valueOf(i6));
        return obj2;
    }

    static void t(AbstractC1232w1 abstractC1232w1, Object obj, Object obj2) {
        android.support.v4.media.session.b.a(obj2);
        throw null;
    }

    static void u(AbstractC1213r2 abstractC1213r2, Object obj, Object obj2) {
        F1 f12 = (F1) obj;
        C1217s2 c1217s2 = f12.zzc;
        C1217s2 c1217s22 = ((F1) obj2).zzc;
        if (!C1217s2.c().equals(c1217s22)) {
            if (C1217s2.c().equals(c1217s2)) {
                c1217s2 = C1217s2.e(c1217s2, c1217s22);
            } else {
                c1217s2.d(c1217s22);
            }
        }
        f12.zzc = c1217s2;
    }

    public static void v(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.b(i5, list, z5);
    }

    public static void w(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.f(i5, list, z5);
    }

    public static void x(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.d(i5, list, z5);
    }

    public static void y(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.c(i5, list, z5);
    }

    public static void z(int i5, List list, C2 c22, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c22.e(i5, list, z5);
    }
}
