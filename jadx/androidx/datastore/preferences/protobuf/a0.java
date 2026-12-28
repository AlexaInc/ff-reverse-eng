package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0491u;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Class f6472a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final f0 f6473b = B();

    /* renamed from: c, reason: collision with root package name */
    private static final f0 f6474c = new h0();

    private static Class A() {
        if (U.f6462d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static f0 B() {
        try {
            Class C5 = C();
            if (C5 == null) {
                return null;
            }
            return (f0) C5.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class C() {
        if (U.f6462d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static void D(AbstractC0485n abstractC0485n, Object obj, Object obj2) {
        C0488q c5 = abstractC0485n.c(obj2);
        if (c5.j()) {
            return;
        }
        abstractC0485n.d(obj).p(c5);
    }

    static void E(E e5, Object obj, Object obj2, long j5) {
        i0.O(obj, j5, e5.mergeFrom(i0.z(obj, j5), i0.z(obj2, j5)));
    }

    static void F(f0 f0Var, Object obj, Object obj2) {
        f0Var.p(obj, f0Var.k(f0Var.g(obj), f0Var.g(obj2)));
    }

    public static void G(Class cls) {
        Class cls2;
        if (!AbstractC0490t.class.isAssignableFrom(cls) && !U.f6462d && (cls2 = f6472a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static Object I(Object obj, int i5, int i6, Object obj2, f0 f0Var) {
        if (obj2 == null) {
            obj2 = f0Var.f(obj);
        }
        f0Var.e(obj2, i5, i6);
        return obj2;
    }

    public static f0 J() {
        return f6473b;
    }

    public static f0 K() {
        return f6474c;
    }

    public static void L(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeBoolList(i5, list, z5);
    }

    public static void M(int i5, List list, l0 l0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeBytesList(i5, list);
    }

    public static void N(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeDoubleList(i5, list, z5);
    }

    public static void O(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeEnumList(i5, list, z5);
    }

    public static void P(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeFixed32List(i5, list, z5);
    }

    public static void Q(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeFixed64List(i5, list, z5);
    }

    public static void R(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeFloatList(i5, list, z5);
    }

    public static void S(int i5, List list, l0 l0Var, Y y5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.b(i5, list, y5);
    }

    public static void T(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeInt32List(i5, list, z5);
    }

    public static void U(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeInt64List(i5, list, z5);
    }

    public static void V(int i5, List list, l0 l0Var, Y y5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.a(i5, list, y5);
    }

    public static void W(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeSFixed32List(i5, list, z5);
    }

    public static void X(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeSFixed64List(i5, list, z5);
    }

    public static void Y(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeSInt32List(i5, list, z5);
    }

    public static void Z(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeSInt64List(i5, list, z5);
    }

    static int a(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(size) : size * AbstractC0480i.c(i5, true);
    }

    public static void a0(int i5, List list, l0 l0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeStringList(i5, list);
    }

    static int b(List list) {
        return list.size();
    }

    public static void b0(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeUInt32List(i5, list, z5);
    }

    static int c(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O5 = size * AbstractC0480i.O(i5);
        for (int i6 = 0; i6 < list.size(); i6++) {
            O5 += AbstractC0480i.g((AbstractC0477f) list.get(i6));
        }
        return O5;
    }

    public static void c0(int i5, List list, l0 l0Var, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0Var.writeUInt64List(i5, list, z5);
    }

    static int d(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e5 = e(list);
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(e5) : e5 + (size * AbstractC0480i.O(i5));
    }

    static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC0480i.k(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    static int f(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(size * 4) : size * AbstractC0480i.l(i5, 0);
    }

    static int g(List list) {
        return list.size() * 4;
    }

    static int h(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(size * 8) : size * AbstractC0480i.n(i5, 0L);
    }

    static int i(List list) {
        return list.size() * 8;
    }

    static int j(int i5, List list, Y y5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += AbstractC0480i.r(i5, (J) list.get(i7), y5);
        }
        return i6;
    }

    static int k(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int l5 = l(list);
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(l5) : l5 + (size * AbstractC0480i.O(i5));
    }

    static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC0480i.v(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    static int m(int i5, List list, boolean z5) {
        if (list.size() == 0) {
            return 0;
        }
        int n5 = n(list);
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(n5) : n5 + (list.size() * AbstractC0480i.O(i5));
    }

    static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC0480i.x(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    static int o(int i5, Object obj, Y y5) {
        return AbstractC0480i.z(i5, (J) obj, y5);
    }

    static int p(int i5, List list, Y y5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O5 = AbstractC0480i.O(i5) * size;
        for (int i6 = 0; i6 < size; i6++) {
            O5 += AbstractC0480i.B((J) list.get(i6), y5);
        }
        return O5;
    }

    static int q(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int r5 = r(list);
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(r5) : r5 + (size * AbstractC0480i.O(i5));
    }

    static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC0480i.J(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    static int s(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int t5 = t(list);
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(t5) : t5 + (size * AbstractC0480i.O(i5));
    }

    static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC0480i.L(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    static int u(int i5, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O5 = AbstractC0480i.O(i5) * size;
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = list.get(i6);
            O5 += obj instanceof AbstractC0477f ? AbstractC0480i.g((AbstractC0477f) obj) : AbstractC0480i.N((String) obj);
        }
        return O5;
    }

    static int v(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w5 = w(list);
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(w5) : w5 + (size * AbstractC0480i.O(i5));
    }

    static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC0480i.Q(((Integer) list.get(i6)).intValue());
        }
        return i5;
    }

    static int x(int i5, List list, boolean z5) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int y5 = y(list);
        return z5 ? AbstractC0480i.O(i5) + AbstractC0480i.y(y5) : y5 + (size * AbstractC0480i.O(i5));
    }

    static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += AbstractC0480i.S(((Long) list.get(i6)).longValue());
        }
        return i5;
    }

    static Object z(Object obj, int i5, List list, AbstractC0491u.a aVar, Object obj2, f0 f0Var) {
        if (aVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!aVar.isInRange(intValue)) {
                    obj2 = I(obj, i5, intValue, obj2, f0Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Integer num = (Integer) list.get(i7);
            int intValue2 = num.intValue();
            if (aVar.isInRange(intValue2)) {
                if (i7 != i6) {
                    list.set(i6, num);
                }
                i6++;
            } else {
                obj2 = I(obj, i5, intValue2, obj2, f0Var);
            }
        }
        if (i6 != size) {
            list.subList(i6, size).clear();
        }
        return obj2;
    }
}
