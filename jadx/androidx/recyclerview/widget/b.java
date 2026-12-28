package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    final InterfaceC0115b f8031a;

    /* renamed from: b, reason: collision with root package name */
    final a f8032b = new a();

    /* renamed from: c, reason: collision with root package name */
    final List f8033c = new ArrayList();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        long f8034a = 0;

        /* renamed from: b, reason: collision with root package name */
        a f8035b;

        a() {
        }

        private void c() {
            if (this.f8035b == null) {
                this.f8035b = new a();
            }
        }

        void a(int i5) {
            if (i5 < 64) {
                this.f8034a &= ~(1 << i5);
                return;
            }
            a aVar = this.f8035b;
            if (aVar != null) {
                aVar.a(i5 - 64);
            }
        }

        int b(int i5) {
            a aVar = this.f8035b;
            return aVar == null ? i5 >= 64 ? Long.bitCount(this.f8034a) : Long.bitCount(this.f8034a & ((1 << i5) - 1)) : i5 < 64 ? Long.bitCount(this.f8034a & ((1 << i5) - 1)) : aVar.b(i5 - 64) + Long.bitCount(this.f8034a);
        }

        boolean d(int i5) {
            if (i5 < 64) {
                return (this.f8034a & (1 << i5)) != 0;
            }
            c();
            return this.f8035b.d(i5 - 64);
        }

        void e(int i5, boolean z5) {
            if (i5 >= 64) {
                c();
                this.f8035b.e(i5 - 64, z5);
                return;
            }
            long j5 = this.f8034a;
            boolean z6 = (Long.MIN_VALUE & j5) != 0;
            long j6 = (1 << i5) - 1;
            this.f8034a = ((j5 & (~j6)) << 1) | (j5 & j6);
            if (z5) {
                h(i5);
            } else {
                a(i5);
            }
            if (z6 || this.f8035b != null) {
                c();
                this.f8035b.e(0, z6);
            }
        }

        boolean f(int i5) {
            if (i5 >= 64) {
                c();
                return this.f8035b.f(i5 - 64);
            }
            long j5 = 1 << i5;
            long j6 = this.f8034a;
            boolean z5 = (j6 & j5) != 0;
            long j7 = j6 & (~j5);
            this.f8034a = j7;
            long j8 = j5 - 1;
            this.f8034a = (j7 & j8) | Long.rotateRight((~j8) & j7, 1);
            a aVar = this.f8035b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f8035b.f(0);
            }
            return z5;
        }

        void g() {
            this.f8034a = 0L;
            a aVar = this.f8035b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i5) {
            if (i5 < 64) {
                this.f8034a |= 1 << i5;
            } else {
                c();
                this.f8035b.h(i5 - 64);
            }
        }

        public String toString() {
            if (this.f8035b == null) {
                return Long.toBinaryString(this.f8034a);
            }
            return this.f8035b.toString() + "xx" + Long.toBinaryString(this.f8034a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    interface InterfaceC0115b {
        View a(int i5);

        void b(View view);

        int c();

        void d();

        int e(View view);

        RecyclerView.B f(View view);

        void g(int i5);

        void h(View view);

        void i(View view, int i5);

        void j(int i5);

        void k(View view, int i5, ViewGroup.LayoutParams layoutParams);
    }

    b(InterfaceC0115b interfaceC0115b) {
        this.f8031a = interfaceC0115b;
    }

    private int h(int i5) {
        if (i5 < 0) {
            return -1;
        }
        int c5 = this.f8031a.c();
        int i6 = i5;
        while (i6 < c5) {
            int b5 = i5 - (i6 - this.f8032b.b(i6));
            if (b5 == 0) {
                while (this.f8032b.d(i6)) {
                    i6++;
                }
                return i6;
            }
            i6 += b5;
        }
        return -1;
    }

    private void l(View view) {
        this.f8033c.add(view);
        this.f8031a.b(view);
    }

    private boolean t(View view) {
        if (!this.f8033c.remove(view)) {
            return false;
        }
        this.f8031a.h(view);
        return true;
    }

    void a(View view, int i5, boolean z5) {
        int c5 = i5 < 0 ? this.f8031a.c() : h(i5);
        this.f8032b.e(c5, z5);
        if (z5) {
            l(view);
        }
        this.f8031a.i(view, c5);
    }

    void b(View view, boolean z5) {
        a(view, -1, z5);
    }

    void c(View view, int i5, ViewGroup.LayoutParams layoutParams, boolean z5) {
        int c5 = i5 < 0 ? this.f8031a.c() : h(i5);
        this.f8032b.e(c5, z5);
        if (z5) {
            l(view);
        }
        this.f8031a.k(view, c5, layoutParams);
    }

    void d(int i5) {
        int h5 = h(i5);
        this.f8032b.f(h5);
        this.f8031a.g(h5);
    }

    View e(int i5) {
        int size = this.f8033c.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) this.f8033c.get(i6);
            RecyclerView.B f5 = this.f8031a.f(view);
            if (f5.m() == i5 && !f5.t() && !f5.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i5) {
        return this.f8031a.a(h(i5));
    }

    int g() {
        return this.f8031a.c() - this.f8033c.size();
    }

    View i(int i5) {
        return this.f8031a.a(i5);
    }

    int j() {
        return this.f8031a.c();
    }

    void k(View view) {
        int e5 = this.f8031a.e(view);
        if (e5 >= 0) {
            this.f8032b.h(e5);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int e5 = this.f8031a.e(view);
        if (e5 == -1 || this.f8032b.d(e5)) {
            return -1;
        }
        return e5 - this.f8032b.b(e5);
    }

    boolean n(View view) {
        return this.f8033c.contains(view);
    }

    void o() {
        this.f8032b.g();
        for (int size = this.f8033c.size() - 1; size >= 0; size--) {
            this.f8031a.h((View) this.f8033c.get(size));
            this.f8033c.remove(size);
        }
        this.f8031a.d();
    }

    void p(View view) {
        int e5 = this.f8031a.e(view);
        if (e5 < 0) {
            return;
        }
        if (this.f8032b.f(e5)) {
            t(view);
        }
        this.f8031a.j(e5);
    }

    void q(int i5) {
        int h5 = h(i5);
        View a5 = this.f8031a.a(h5);
        if (a5 == null) {
            return;
        }
        if (this.f8032b.f(h5)) {
            t(a5);
        }
        this.f8031a.j(h5);
    }

    boolean r(View view) {
        int e5 = this.f8031a.e(view);
        if (e5 == -1) {
            t(view);
            return true;
        }
        if (!this.f8032b.d(e5)) {
            return false;
        }
        this.f8032b.f(e5);
        t(view);
        this.f8031a.j(e5);
        return true;
    }

    void s(View view) {
        int e5 = this.f8031a.e(view);
        if (e5 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f8032b.d(e5)) {
            this.f8032b.a(e5);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f8032b.toString() + ", hidden list:" + this.f8033c.size();
    }
}
