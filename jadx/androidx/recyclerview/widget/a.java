package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class a implements h.a {

    /* renamed from: a, reason: collision with root package name */
    private V.d f8019a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f8020b;

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f8021c;

    /* renamed from: d, reason: collision with root package name */
    final InterfaceC0114a f8022d;

    /* renamed from: e, reason: collision with root package name */
    Runnable f8023e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f8024f;

    /* renamed from: g, reason: collision with root package name */
    final h f8025g;

    /* renamed from: h, reason: collision with root package name */
    private int f8026h;

    /* renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0114a {
        void a(int i5, int i6);

        void b(b bVar);

        void c(int i5, int i6, Object obj);

        void d(b bVar);

        RecyclerView.B e(int i5);

        void f(int i5, int i6);

        void g(int i5, int i6);

        void h(int i5, int i6);
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        int f8027a;

        /* renamed from: b, reason: collision with root package name */
        int f8028b;

        /* renamed from: c, reason: collision with root package name */
        Object f8029c;

        /* renamed from: d, reason: collision with root package name */
        int f8030d;

        b(int i5, int i6, int i7, Object obj) {
            this.f8027a = i5;
            this.f8028b = i6;
            this.f8030d = i7;
            this.f8029c = obj;
        }

        String a() {
            int i5 = this.f8027a;
            return i5 != 1 ? i5 != 2 ? i5 != 4 ? i5 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i5 = this.f8027a;
            if (i5 != bVar.f8027a) {
                return false;
            }
            if (i5 == 8 && Math.abs(this.f8030d - this.f8028b) == 1 && this.f8030d == bVar.f8028b && this.f8028b == bVar.f8030d) {
                return true;
            }
            if (this.f8030d != bVar.f8030d || this.f8028b != bVar.f8028b) {
                return false;
            }
            Object obj2 = this.f8029c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f8029c)) {
                    return false;
                }
            } else if (bVar.f8029c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f8027a * 31) + this.f8028b) * 31) + this.f8030d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f8028b + "c:" + this.f8030d + ",p:" + this.f8029c + "]";
        }
    }

    a(InterfaceC0114a interfaceC0114a) {
        this(interfaceC0114a, false);
    }

    private void c(b bVar) {
        r(bVar);
    }

    private void d(b bVar) {
        r(bVar);
    }

    private void f(b bVar) {
        boolean z5;
        char c5;
        int i5 = bVar.f8028b;
        int i6 = bVar.f8030d + i5;
        char c6 = 65535;
        int i7 = i5;
        int i8 = 0;
        while (i7 < i6) {
            if (this.f8022d.e(i7) != null || h(i7)) {
                if (c6 == 0) {
                    k(b(2, i5, i8, null));
                    z5 = true;
                } else {
                    z5 = false;
                }
                c5 = 1;
            } else {
                if (c6 == 1) {
                    r(b(2, i5, i8, null));
                    z5 = true;
                } else {
                    z5 = false;
                }
                c5 = 0;
            }
            if (z5) {
                i7 -= i8;
                i6 -= i8;
                i8 = 1;
            } else {
                i8++;
            }
            i7++;
            c6 = c5;
        }
        if (i8 != bVar.f8030d) {
            a(bVar);
            bVar = b(2, i5, i8, null);
        }
        if (c6 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private void g(b bVar) {
        int i5 = bVar.f8028b;
        int i6 = bVar.f8030d + i5;
        int i7 = i5;
        char c5 = 65535;
        int i8 = 0;
        while (i5 < i6) {
            if (this.f8022d.e(i5) != null || h(i5)) {
                if (c5 == 0) {
                    k(b(4, i7, i8, bVar.f8029c));
                    i7 = i5;
                    i8 = 0;
                }
                c5 = 1;
            } else {
                if (c5 == 1) {
                    r(b(4, i7, i8, bVar.f8029c));
                    i7 = i5;
                    i8 = 0;
                }
                c5 = 0;
            }
            i8++;
            i5++;
        }
        if (i8 != bVar.f8030d) {
            Object obj = bVar.f8029c;
            a(bVar);
            bVar = b(4, i7, i8, obj);
        }
        if (c5 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private boolean h(int i5) {
        int size = this.f8021c.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = (b) this.f8021c.get(i6);
            int i7 = bVar.f8027a;
            if (i7 == 8) {
                if (n(bVar.f8030d, i6 + 1) == i5) {
                    return true;
                }
            } else if (i7 == 1) {
                int i8 = bVar.f8028b;
                int i9 = bVar.f8030d + i8;
                while (i8 < i9) {
                    if (n(i8, i6 + 1) == i5) {
                        return true;
                    }
                    i8++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i5;
        int i6 = bVar.f8027a;
        if (i6 == 1 || i6 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int v5 = v(bVar.f8028b, i6);
        int i7 = bVar.f8028b;
        int i8 = bVar.f8027a;
        if (i8 == 2) {
            i5 = 0;
        } else {
            if (i8 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i5 = 1;
        }
        int i9 = 1;
        for (int i10 = 1; i10 < bVar.f8030d; i10++) {
            int v6 = v(bVar.f8028b + (i5 * i10), bVar.f8027a);
            int i11 = bVar.f8027a;
            if (i11 == 2 ? v6 != v5 : !(i11 == 4 && v6 == v5 + 1)) {
                b b5 = b(i11, v5, i9, bVar.f8029c);
                l(b5, i7);
                a(b5);
                if (bVar.f8027a == 4) {
                    i7 += i9;
                }
                v5 = v6;
                i9 = 1;
            } else {
                i9++;
            }
        }
        Object obj = bVar.f8029c;
        a(bVar);
        if (i9 > 0) {
            b b6 = b(bVar.f8027a, v5, i9, obj);
            l(b6, i7);
            a(b6);
        }
    }

    private void r(b bVar) {
        this.f8021c.add(bVar);
        int i5 = bVar.f8027a;
        if (i5 == 1) {
            this.f8022d.g(bVar.f8028b, bVar.f8030d);
            return;
        }
        if (i5 == 2) {
            this.f8022d.f(bVar.f8028b, bVar.f8030d);
            return;
        }
        if (i5 == 4) {
            this.f8022d.c(bVar.f8028b, bVar.f8030d, bVar.f8029c);
        } else {
            if (i5 == 8) {
                this.f8022d.a(bVar.f8028b, bVar.f8030d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int v(int i5, int i6) {
        int i7;
        int i8;
        for (int size = this.f8021c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f8021c.get(size);
            int i9 = bVar.f8027a;
            if (i9 == 8) {
                int i10 = bVar.f8028b;
                int i11 = bVar.f8030d;
                if (i10 < i11) {
                    i8 = i10;
                    i7 = i11;
                } else {
                    i7 = i10;
                    i8 = i11;
                }
                if (i5 < i8 || i5 > i7) {
                    if (i5 < i10) {
                        if (i6 == 1) {
                            bVar.f8028b = i10 + 1;
                            bVar.f8030d = i11 + 1;
                        } else if (i6 == 2) {
                            bVar.f8028b = i10 - 1;
                            bVar.f8030d = i11 - 1;
                        }
                    }
                } else if (i8 == i10) {
                    if (i6 == 1) {
                        bVar.f8030d = i11 + 1;
                    } else if (i6 == 2) {
                        bVar.f8030d = i11 - 1;
                    }
                    i5++;
                } else {
                    if (i6 == 1) {
                        bVar.f8028b = i10 + 1;
                    } else if (i6 == 2) {
                        bVar.f8028b = i10 - 1;
                    }
                    i5--;
                }
            } else {
                int i12 = bVar.f8028b;
                if (i12 <= i5) {
                    if (i9 == 1) {
                        i5 -= bVar.f8030d;
                    } else if (i9 == 2) {
                        i5 += bVar.f8030d;
                    }
                } else if (i6 == 1) {
                    bVar.f8028b = i12 + 1;
                } else if (i6 == 2) {
                    bVar.f8028b = i12 - 1;
                }
            }
        }
        for (int size2 = this.f8021c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f8021c.get(size2);
            if (bVar2.f8027a == 8) {
                int i13 = bVar2.f8030d;
                if (i13 == bVar2.f8028b || i13 < 0) {
                    this.f8021c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f8030d <= 0) {
                this.f8021c.remove(size2);
                a(bVar2);
            }
        }
        return i5;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void a(b bVar) {
        if (this.f8024f) {
            return;
        }
        bVar.f8029c = null;
        this.f8019a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.h.a
    public b b(int i5, int i6, int i7, Object obj) {
        b bVar = (b) this.f8019a.b();
        if (bVar == null) {
            return new b(i5, i6, i7, obj);
        }
        bVar.f8027a = i5;
        bVar.f8028b = i6;
        bVar.f8030d = i7;
        bVar.f8029c = obj;
        return bVar;
    }

    public int e(int i5) {
        int size = this.f8020b.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = (b) this.f8020b.get(i6);
            int i7 = bVar.f8027a;
            if (i7 != 1) {
                if (i7 == 2) {
                    int i8 = bVar.f8028b;
                    if (i8 <= i5) {
                        int i9 = bVar.f8030d;
                        if (i8 + i9 > i5) {
                            return -1;
                        }
                        i5 -= i9;
                    } else {
                        continue;
                    }
                } else if (i7 == 8) {
                    int i10 = bVar.f8028b;
                    if (i10 == i5) {
                        i5 = bVar.f8030d;
                    } else {
                        if (i10 < i5) {
                            i5--;
                        }
                        if (bVar.f8030d <= i5) {
                            i5++;
                        }
                    }
                }
            } else if (bVar.f8028b <= i5) {
                i5 += bVar.f8030d;
            }
        }
        return i5;
    }

    void i() {
        int size = this.f8021c.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f8022d.d((b) this.f8021c.get(i5));
        }
        t(this.f8021c);
        this.f8026h = 0;
    }

    void j() {
        i();
        int size = this.f8020b.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = (b) this.f8020b.get(i5);
            int i6 = bVar.f8027a;
            if (i6 == 1) {
                this.f8022d.d(bVar);
                this.f8022d.g(bVar.f8028b, bVar.f8030d);
            } else if (i6 == 2) {
                this.f8022d.d(bVar);
                this.f8022d.h(bVar.f8028b, bVar.f8030d);
            } else if (i6 == 4) {
                this.f8022d.d(bVar);
                this.f8022d.c(bVar.f8028b, bVar.f8030d, bVar.f8029c);
            } else if (i6 == 8) {
                this.f8022d.d(bVar);
                this.f8022d.a(bVar.f8028b, bVar.f8030d);
            }
            Runnable runnable = this.f8023e;
            if (runnable != null) {
                runnable.run();
            }
        }
        t(this.f8020b);
        this.f8026h = 0;
    }

    void l(b bVar, int i5) {
        this.f8022d.b(bVar);
        int i6 = bVar.f8027a;
        if (i6 == 2) {
            this.f8022d.h(i5, bVar.f8030d);
        } else {
            if (i6 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f8022d.c(i5, bVar.f8030d, bVar.f8029c);
        }
    }

    int m(int i5) {
        return n(i5, 0);
    }

    int n(int i5, int i6) {
        int size = this.f8021c.size();
        while (i6 < size) {
            b bVar = (b) this.f8021c.get(i6);
            int i7 = bVar.f8027a;
            if (i7 == 8) {
                int i8 = bVar.f8028b;
                if (i8 == i5) {
                    i5 = bVar.f8030d;
                } else {
                    if (i8 < i5) {
                        i5--;
                    }
                    if (bVar.f8030d <= i5) {
                        i5++;
                    }
                }
            } else {
                int i9 = bVar.f8028b;
                if (i9 > i5) {
                    continue;
                } else if (i7 == 2) {
                    int i10 = bVar.f8030d;
                    if (i5 < i9 + i10) {
                        return -1;
                    }
                    i5 -= i10;
                } else if (i7 == 1) {
                    i5 += bVar.f8030d;
                }
            }
            i6++;
        }
        return i5;
    }

    boolean o(int i5) {
        return (i5 & this.f8026h) != 0;
    }

    boolean p() {
        return this.f8020b.size() > 0;
    }

    boolean q() {
        return (this.f8021c.isEmpty() || this.f8020b.isEmpty()) ? false : true;
    }

    void s() {
        this.f8025g.b(this.f8020b);
        int size = this.f8020b.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = (b) this.f8020b.get(i5);
            int i6 = bVar.f8027a;
            if (i6 == 1) {
                c(bVar);
            } else if (i6 == 2) {
                f(bVar);
            } else if (i6 == 4) {
                g(bVar);
            } else if (i6 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f8023e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f8020b.clear();
    }

    void t(List list) {
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            a((b) list.get(i5));
        }
        list.clear();
    }

    void u() {
        t(this.f8020b);
        t(this.f8021c);
        this.f8026h = 0;
    }

    a(InterfaceC0114a interfaceC0114a, boolean z5) {
        this.f8019a = new V.e(30);
        this.f8020b = new ArrayList();
        this.f8021c = new ArrayList();
        this.f8026h = 0;
        this.f8022d = interfaceC0114a;
        this.f8024f = z5;
        this.f8025g = new h(this);
    }
}
