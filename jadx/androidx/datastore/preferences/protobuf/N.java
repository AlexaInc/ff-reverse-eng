package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N implements Y {

    /* renamed from: a, reason: collision with root package name */
    private final J f6451a;

    /* renamed from: b, reason: collision with root package name */
    private final f0 f6452b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6453c;

    /* renamed from: d, reason: collision with root package name */
    private final AbstractC0485n f6454d;

    private N(f0 f0Var, AbstractC0485n abstractC0485n, J j5) {
        this.f6452b = f0Var;
        this.f6453c = abstractC0485n.e(j5);
        this.f6454d = abstractC0485n;
        this.f6451a = j5;
    }

    private int c(f0 f0Var, Object obj) {
        return f0Var.i(f0Var.g(obj));
    }

    private void d(f0 f0Var, AbstractC0485n abstractC0485n, Object obj, X x5, C0484m c0484m) {
        f0 f0Var2;
        Object f5 = f0Var.f(obj);
        C0488q d5 = abstractC0485n.d(obj);
        while (x5.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                f0Var2 = f0Var;
                AbstractC0485n abstractC0485n2 = abstractC0485n;
                X x6 = x5;
                C0484m c0484m2 = c0484m;
                try {
                    if (!f(x6, c0484m2, abstractC0485n2, d5, f0Var2, f5)) {
                        f0Var2.o(obj, f5);
                        return;
                    }
                    x5 = x6;
                    c0484m = c0484m2;
                    abstractC0485n = abstractC0485n2;
                    f0Var = f0Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    f0Var2.o(obj, f5);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                f0Var2 = f0Var;
            }
        }
        f0Var.o(obj, f5);
    }

    static N e(f0 f0Var, AbstractC0485n abstractC0485n, J j5) {
        return new N(f0Var, abstractC0485n, j5);
    }

    private boolean f(X x5, C0484m c0484m, AbstractC0485n abstractC0485n, C0488q c0488q, f0 f0Var, Object obj) {
        int tag = x5.getTag();
        int i5 = 0;
        if (tag != k0.f6581a) {
            if (k0.b(tag) != 2) {
                return x5.skipField();
            }
            Object b5 = abstractC0485n.b(c0484m, this.f6451a, k0.a(tag));
            if (b5 == null) {
                return f0Var.m(obj, x5, 0);
            }
            abstractC0485n.h(x5, b5, c0484m, c0488q);
            return true;
        }
        Object obj2 = null;
        AbstractC0477f abstractC0477f = null;
        while (x5.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = x5.getTag();
            if (tag2 == k0.f6583c) {
                i5 = x5.readUInt32();
                obj2 = abstractC0485n.b(c0484m, this.f6451a, i5);
            } else if (tag2 == k0.f6584d) {
                if (obj2 != null) {
                    abstractC0485n.h(x5, obj2, c0484m, c0488q);
                } else {
                    abstractC0477f = x5.readBytes();
                }
            } else if (!x5.skipField()) {
                break;
            }
        }
        if (x5.getTag() != k0.f6582b) {
            throw C0492v.b();
        }
        if (abstractC0477f != null) {
            if (obj2 != null) {
                abstractC0485n.i(abstractC0477f, obj2, c0484m, c0488q);
            } else {
                f0Var.d(obj, i5, abstractC0477f);
            }
        }
        return true;
    }

    private void g(f0 f0Var, Object obj, l0 l0Var) {
        f0Var.s(f0Var.g(obj), l0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void a(Object obj, X x5, C0484m c0484m) {
        d(this.f6452b, this.f6454d, obj, x5, c0484m);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void b(Object obj, l0 l0Var) {
        Iterator n5 = this.f6454d.c(obj).n();
        if (n5.hasNext()) {
            android.support.v4.media.session.b.a(((Map.Entry) n5.next()).getKey());
            throw null;
        }
        g(this.f6452b, obj, l0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public boolean equals(Object obj, Object obj2) {
        if (!this.f6452b.g(obj).equals(this.f6452b.g(obj2))) {
            return false;
        }
        if (this.f6453c) {
            return this.f6454d.c(obj).equals(this.f6454d.c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public int getSerializedSize(Object obj) {
        int c5 = c(this.f6452b, obj);
        return this.f6453c ? c5 + this.f6454d.c(obj).f() : c5;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public int hashCode(Object obj) {
        int hashCode = this.f6452b.g(obj).hashCode();
        return this.f6453c ? (hashCode * 53) + this.f6454d.c(obj).hashCode() : hashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean isInitialized(Object obj) {
        return this.f6454d.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void makeImmutable(Object obj) {
        this.f6452b.j(obj);
        this.f6454d.f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void mergeFrom(Object obj, Object obj2) {
        a0.F(this.f6452b, obj, obj2);
        if (this.f6453c) {
            a0.D(this.f6454d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public Object newInstance() {
        J j5 = this.f6451a;
        return j5 instanceof AbstractC0490t ? ((AbstractC0490t) j5).E() : j5.newBuilderForType().buildPartial();
    }
}
