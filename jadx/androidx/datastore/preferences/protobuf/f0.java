package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f6510a = 100;

    f0() {
    }

    private final void l(Object obj, X x5, int i5) {
        while (x5.getFieldNumber() != Integer.MAX_VALUE && m(obj, x5, i5)) {
        }
    }

    abstract void a(Object obj, int i5, int i6);

    abstract void b(Object obj, int i5, long j5);

    abstract void c(Object obj, int i5, Object obj2);

    abstract void d(Object obj, int i5, AbstractC0477f abstractC0477f);

    abstract void e(Object obj, int i5, long j5);

    abstract Object f(Object obj);

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    final boolean m(Object obj, X x5, int i5) {
        int tag = x5.getTag();
        int a5 = k0.a(tag);
        int b5 = k0.b(tag);
        if (b5 == 0) {
            e(obj, a5, x5.readInt64());
            return true;
        }
        if (b5 == 1) {
            b(obj, a5, x5.readFixed64());
            return true;
        }
        if (b5 == 2) {
            d(obj, a5, x5.readBytes());
            return true;
        }
        if (b5 != 3) {
            if (b5 == 4) {
                return false;
            }
            if (b5 != 5) {
                throw C0492v.e();
            }
            a(obj, a5, x5.readFixed32());
            return true;
        }
        Object n5 = n();
        int c5 = k0.c(a5, 4);
        int i6 = i5 + 1;
        if (i6 >= f6510a) {
            throw C0492v.i();
        }
        l(n5, x5, i6);
        if (c5 != x5.getTag()) {
            throw C0492v.b();
        }
        c(obj, a5, r(n5));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(X x5);

    abstract Object r(Object obj);

    abstract void s(Object obj, l0 l0Var);

    abstract void t(Object obj, l0 l0Var);
}
