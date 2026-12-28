package com.google.android.gms.internal.drive;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class E1 {

    /* renamed from: a, reason: collision with root package name */
    private static final Class f13742a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final T1 f13743b = D(false);

    /* renamed from: c, reason: collision with root package name */
    private static final T1 f13744c = D(true);

    /* renamed from: d, reason: collision with root package name */
    private static final T1 f13745d = new V1();

    private static Class A() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class B() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int C(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += D0.q(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    private static T1 D(boolean z5) {
        try {
            Class B5 = B();
            if (B5 == null) {
                return null;
            }
            return (T1) B5.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z5));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void E(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.A(i5, list, z5);
    }

    static int F(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += D0.r(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    public static void G(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.c(i5, list, z5);
    }

    public static void H(Class cls) {
        Class cls2;
        if (!T0.class.isAssignableFrom(cls) && (cls2 = f13742a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static int I(List list) {
        return list.size() << 2;
    }

    public static void J(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.j(i5, list, z5);
    }

    static int K(List list) {
        return list.size() << 3;
    }

    public static void L(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.d(i5, list, z5);
    }

    static int M(List list) {
        return list.size();
    }

    public static void N(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.F(i5, list, z5);
    }

    public static void O(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.q(i5, list, z5);
    }

    public static void P(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.u(i5, list, z5);
    }

    public static void Q(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.l(i5, list, z5);
    }

    public static void R(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.h(i5, list, z5);
    }

    static int S(int i5, List list, boolean z5) {
        if (list.size() == 0) {
            return 0;
        }
        return a(list) + (list.size() * D0.o(i5));
    }

    static int T(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return h(list) + (size * D0.o(i5));
    }

    static int U(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return o(list) + (size * D0.o(i5));
    }

    static int V(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s(list) + (size * D0.o(i5));
    }

    static int W(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return v(list) + (size * D0.o(i5));
    }

    static int X(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C(list) + (size * D0.o(i5));
    }

    static int Y(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return F(list) + (size * D0.o(i5));
    }

    static int Z(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * D0.k0(i5, 0);
    }

    static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += D0.s0(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    static int a0(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * D0.g0(i5, 0L);
    }

    public static void b(int i5, List list, o2 o2Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.O(i5, list);
    }

    static int b0(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * D0.M(i5, true);
    }

    public static void c(int i5, List list, o2 o2Var, C1 c12) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.G(i5, list, c12);
    }

    public static void d(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.f(i5, list, z5);
    }

    static void e(I0 i02, Object obj, Object obj2) {
        M0 c5 = i02.c(obj2);
        if (c5.f13810a.isEmpty()) {
            return;
        }
        i02.d(obj).e(c5);
    }

    static void f(InterfaceC0863l1 interfaceC0863l1, Object obj, Object obj2, long j5) {
        a2.g(obj, j5, interfaceC0863l1.e(a2.G(obj, j5), a2.G(obj2, j5)));
    }

    static void g(T1 t12, Object obj, Object obj2) {
        t12.d(obj, t12.e(t12.g(obj), t12.g(obj2)));
    }

    static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += D0.t0(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    public static void i(int i5, List list, o2 o2Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.I(i5, list);
    }

    public static void j(int i5, List list, o2 o2Var, C1 c12) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.K(i5, list, c12);
    }

    public static void k(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.M(i5, list, z5);
    }

    static int l(int i5, Object obj, C1 c12) {
        return D0.B(i5, (InterfaceC0878q1) obj, c12);
    }

    static int m(int i5, List list) {
        int size = list.size();
        int i6 = 0;
        if (size == 0) {
            return 0;
        }
        int o5 = D0.o(i5) * size;
        if (!(list instanceof InterfaceC0833b1)) {
            while (i6 < size) {
                Object obj = list.get(i6);
                o5 += obj instanceof AbstractC0874p0 ? D0.D((AbstractC0874p0) obj) : D0.p0((String) obj);
                i6++;
            }
            return o5;
        }
        InterfaceC0833b1 interfaceC0833b1 = (InterfaceC0833b1) list;
        while (i6 < size) {
            Object V12 = interfaceC0833b1.V1(i6);
            o5 += V12 instanceof AbstractC0874p0 ? D0.D((AbstractC0874p0) V12) : D0.p0((String) V12);
            i6++;
        }
        return o5;
    }

    static int n(int i5, List list, C1 c12) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int o5 = D0.o(i5) * size;
        for (int i6 = 0; i6 < size; i6++) {
            o5 += D0.b((InterfaceC0878q1) list.get(i6), c12);
        }
        return o5;
    }

    static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += D0.u0(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    public static void p(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.b(i5, list, z5);
    }

    static int q(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int o5 = size * D0.o(i5);
        for (int i6 = 0; i6 < list.size(); i6++) {
            o5 += D0.D((AbstractC0874p0) list.get(i6));
        }
        return o5;
    }

    static int r(int i5, List list, C1 c12) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += D0.L(i5, (InterfaceC0878q1) list.get(i7), c12);
        }
        return i6;
    }

    static int s(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += D0.u(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    public static void t(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.D(i5, list, z5);
    }

    static boolean u(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int v(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += D0.p(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    public static void w(int i5, List list, o2 o2Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        o2Var.e(i5, list, z5);
    }

    public static T1 x() {
        return f13743b;
    }

    public static T1 y() {
        return f13744c;
    }

    public static T1 z() {
        return f13745d;
    }
}
