package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class k0 {
    k0() {
    }

    abstract void a(java.lang.Object obj, int i9, int i10);

    abstract void b(java.lang.Object obj, int i9, long j9);

    abstract void c(java.lang.Object obj, int i9, java.lang.Object obj2);

    abstract void d(java.lang.Object obj, int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h);

    abstract void e(java.lang.Object obj, int i9, long j9);

    abstract java.lang.Object f(java.lang.Object obj);

    abstract java.lang.Object g(java.lang.Object obj);

    abstract int h(java.lang.Object obj);

    abstract int i(java.lang.Object obj);

    abstract void j(java.lang.Object obj);

    abstract java.lang.Object k(java.lang.Object obj, java.lang.Object obj2);

    final void l(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.d0 d0Var) {
        while (d0Var.getFieldNumber() != Integer.MAX_VALUE && m(obj, d0Var)) {
        }
    }

    final boolean m(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.d0 d0Var) {
        int tag = d0Var.getTag();
        int a9 = com.google.crypto.tink.shaded.protobuf.q0.a(tag);
        int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(tag);
        if (b9 == 0) {
            e(obj, a9, d0Var.readInt64());
            return true;
        }
        if (b9 == 1) {
            b(obj, a9, d0Var.readFixed64());
            return true;
        }
        if (b9 == 2) {
            d(obj, a9, d0Var.readBytes());
            return true;
        }
        if (b9 != 3) {
            if (b9 == 4) {
                return false;
            }
            if (b9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            a(obj, a9, d0Var.readFixed32());
            return true;
        }
        java.lang.Object n9 = n();
        int c9 = com.google.crypto.tink.shaded.protobuf.q0.c(a9, 4);
        l(n9, d0Var);
        if (c9 != d0Var.getTag()) {
            throw com.google.crypto.tink.shaded.protobuf.A.b();
        }
        c(obj, a9, r(n9));
        return true;
    }

    abstract java.lang.Object n();

    abstract void o(java.lang.Object obj, java.lang.Object obj2);

    abstract void p(java.lang.Object obj, java.lang.Object obj2);

    abstract boolean q(com.google.crypto.tink.shaded.protobuf.d0 d0Var);

    abstract java.lang.Object r(java.lang.Object obj);

    abstract void s(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.r0 r0Var);

    abstract void t(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.r0 r0Var);
}
