package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class K5 {

    /* renamed from: a, reason: collision with root package name */
    private static final O5 f14311a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f14312b = 0;

    static {
        int i5 = F5.f14267d;
        f14311a = new Q5();
    }

    public static void A(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.A(i5, list, z6);
    }

    public static void B(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.o(i5, list, z6);
    }

    public static void C(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.x(i5, list, z6);
    }

    public static void D(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.j(i5, list, z6);
    }

    public static void E(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.n(i5, list, z6);
    }

    public static void a(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.s(i5, list, z6);
    }

    public static void b(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.z(i5, list, z6);
    }

    public static void c(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.m(i5, list, z6);
    }

    public static void d(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.v(i5, list, z6);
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
        if (!(list instanceof C0911a5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += L4.a(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += L4.a(c0911a5.c(i5));
            i5++;
        }
        return i7;
    }

    static int g(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (L4.z(i5 << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (L4.z(i5 << 3) + 8);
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
        if (!(list instanceof C0911a5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += L4.a(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += L4.a(c0911a5.c(i5));
            i5++;
        }
        return i7;
    }

    static int l(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1019m5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += L4.a(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += L4.a(c1019m5.i(i5));
            i5++;
        }
        return i7;
    }

    static int m(int i5, Object obj, I5 i52) {
        return L4.z(i5 << 3) + L4.x((InterfaceC1108x5) obj, i52);
    }

    static int n(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0911a5)) {
            int i6 = 0;
            while (i5 < size) {
                int intValue = ((Integer) list.get(i5)).intValue();
                i6 += L4.z((intValue >> 31) ^ (intValue + intValue));
                i5++;
            }
            return i6;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        int i7 = 0;
        while (i5 < size) {
            int c5 = c0911a5.c(i5);
            i7 += L4.z((c5 >> 31) ^ (c5 + c5));
            i5++;
        }
        return i7;
    }

    static int o(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1019m5)) {
            int i6 = 0;
            while (i5 < size) {
                long longValue = ((Long) list.get(i5)).longValue();
                i6 += L4.a((longValue >> 63) ^ (longValue + longValue));
                i5++;
            }
            return i6;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        int i7 = 0;
        while (i5 < size) {
            long i8 = c1019m5.i(i5);
            i7 += L4.a((i8 >> 63) ^ (i8 + i8));
            i5++;
        }
        return i7;
    }

    static int p(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C0911a5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += L4.z(((Integer) list.get(i5)).intValue());
                i5++;
            }
            return i6;
        }
        C0911a5 c0911a5 = (C0911a5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += L4.z(c0911a5.c(i5));
            i5++;
        }
        return i7;
    }

    static int q(List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1019m5)) {
            int i6 = 0;
            while (i5 < size) {
                i6 += L4.a(((Long) list.get(i5)).longValue());
                i5++;
            }
            return i6;
        }
        C1019m5 c1019m5 = (C1019m5) list;
        int i7 = 0;
        while (i5 < size) {
            i7 += L4.a(c1019m5.i(i5));
            i5++;
        }
        return i7;
    }

    public static O5 r() {
        return f14311a;
    }

    static Object s(Object obj, int i5, int i6, Object obj2, O5 o5) {
        Object obj3 = obj2;
        if (obj2 == null) {
            Z4 z42 = (Z4) obj;
            P5 p5 = z42.zzc;
            obj3 = p5;
            if (p5 == P5.c()) {
                P5 f5 = P5.f();
                z42.zzc = f5;
                obj3 = f5;
            }
        }
        ((P5) obj3).j(i5 << 3, Long.valueOf(i6));
        return obj3;
    }

    static void t(Q4 q42, Object obj, Object obj2) {
        android.support.v4.media.session.b.a(obj2);
        throw null;
    }

    static void u(O5 o5, Object obj, Object obj2) {
        Z4 z42 = (Z4) obj;
        P5 p5 = z42.zzc;
        P5 p52 = ((Z4) obj2).zzc;
        if (!P5.c().equals(p52)) {
            if (P5.c().equals(p5)) {
                p5 = P5.e(p5, p52);
            } else {
                p5.d(p52);
            }
        }
        z42.zzc = p5;
    }

    public static void v(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.b(i5, list, z6);
    }

    public static void w(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.f(i5, list, z6);
    }

    public static void x(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.d(i5, list, z6);
    }

    public static void y(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.c(i5, list, z6);
    }

    public static void z(int i5, List list, Z5 z5, boolean z6) {
        if (list == null || list.isEmpty()) {
            return;
        }
        z5.e(i5, list, z6);
    }
}
