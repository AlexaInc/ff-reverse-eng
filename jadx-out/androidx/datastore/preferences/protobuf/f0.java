package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f9476a = 100;

    f0() {
    }

    private final void l(java.lang.Object obj, androidx.datastore.preferences.protobuf.X x9, int i9) {
        while (x9.getFieldNumber() != Integer.MAX_VALUE && m(obj, x9, i9)) {
        }
    }

    abstract void a(java.lang.Object obj, int i9, int i10);

    abstract void b(java.lang.Object obj, int i9, long j9);

    abstract void c(java.lang.Object obj, int i9, java.lang.Object obj2);

    abstract void d(java.lang.Object obj, int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f);

    abstract void e(java.lang.Object obj, int i9, long j9);

    abstract java.lang.Object f(java.lang.Object obj);

    abstract java.lang.Object g(java.lang.Object obj);

    abstract int h(java.lang.Object obj);

    abstract int i(java.lang.Object obj);

    abstract void j(java.lang.Object obj);

    abstract java.lang.Object k(java.lang.Object obj, java.lang.Object obj2);

    final boolean m(java.lang.Object obj, androidx.datastore.preferences.protobuf.X x9, int i9) {
        int tag = x9.getTag();
        int a9 = androidx.datastore.preferences.protobuf.k0.a(tag);
        int b9 = androidx.datastore.preferences.protobuf.k0.b(tag);
        if (b9 == 0) {
            e(obj, a9, x9.readInt64());
            return true;
        }
        if (b9 == 1) {
            b(obj, a9, x9.readFixed64());
            return true;
        }
        if (b9 == 2) {
            d(obj, a9, x9.readBytes());
            return true;
        }
        if (b9 != 3) {
            if (b9 == 4) {
                return false;
            }
            if (b9 != 5) {
                throw androidx.datastore.preferences.protobuf.C0830v.e();
            }
            a(obj, a9, x9.readFixed32());
            return true;
        }
        java.lang.Object n9 = n();
        int c9 = androidx.datastore.preferences.protobuf.k0.c(a9, 4);
        int i10 = i9 + 1;
        if (i10 >= f9476a) {
            throw androidx.datastore.preferences.protobuf.C0830v.i();
        }
        l(n9, x9, i10);
        if (c9 != x9.getTag()) {
            throw androidx.datastore.preferences.protobuf.C0830v.b();
        }
        c(obj, a9, r(n9));
        return true;
    }

    abstract java.lang.Object n();

    abstract void o(java.lang.Object obj, java.lang.Object obj2);

    abstract void p(java.lang.Object obj, java.lang.Object obj2);

    abstract boolean q(androidx.datastore.preferences.protobuf.X x9);

    abstract java.lang.Object r(java.lang.Object obj);

    abstract void s(java.lang.Object obj, androidx.datastore.preferences.protobuf.l0 l0Var);

    abstract void t(java.lang.Object obj, androidx.datastore.preferences.protobuf.l0 l0Var);
}
