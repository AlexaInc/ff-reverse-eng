package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class p {

    /* renamed from: a, reason: collision with root package name */
    final b f8172a;

    /* renamed from: b, reason: collision with root package name */
    a f8173b = new a();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f8174a = 0;

        /* renamed from: b, reason: collision with root package name */
        int f8175b;

        /* renamed from: c, reason: collision with root package name */
        int f8176c;

        /* renamed from: d, reason: collision with root package name */
        int f8177d;

        /* renamed from: e, reason: collision with root package name */
        int f8178e;

        a() {
        }

        void a(int i5) {
            this.f8174a = i5 | this.f8174a;
        }

        boolean b() {
            int i5 = this.f8174a;
            if ((i5 & 7) != 0 && (i5 & c(this.f8177d, this.f8175b)) == 0) {
                return false;
            }
            int i6 = this.f8174a;
            if ((i6 & 112) != 0 && (i6 & (c(this.f8177d, this.f8176c) << 4)) == 0) {
                return false;
            }
            int i7 = this.f8174a;
            if ((i7 & 1792) != 0 && (i7 & (c(this.f8178e, this.f8175b) << 8)) == 0) {
                return false;
            }
            int i8 = this.f8174a;
            return (i8 & 28672) == 0 || (i8 & (c(this.f8178e, this.f8176c) << 12)) != 0;
        }

        int c(int i5, int i6) {
            if (i5 > i6) {
                return 1;
            }
            return i5 == i6 ? 2 : 4;
        }

        void d() {
            this.f8174a = 0;
        }

        void e(int i5, int i6, int i7, int i8) {
            this.f8175b = i5;
            this.f8176c = i6;
            this.f8177d = i7;
            this.f8178e = i8;
        }
    }

    interface b {
        View a(int i5);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    p(b bVar) {
        this.f8172a = bVar;
    }

    View a(int i5, int i6, int i7, int i8) {
        int c5 = this.f8172a.c();
        int d5 = this.f8172a.d();
        int i9 = i6 > i5 ? 1 : -1;
        View view = null;
        while (i5 != i6) {
            View a5 = this.f8172a.a(i5);
            this.f8173b.e(c5, d5, this.f8172a.b(a5), this.f8172a.e(a5));
            if (i7 != 0) {
                this.f8173b.d();
                this.f8173b.a(i7);
                if (this.f8173b.b()) {
                    return a5;
                }
            }
            if (i8 != 0) {
                this.f8173b.d();
                this.f8173b.a(i8);
                if (this.f8173b.b()) {
                    view = a5;
                }
            }
            i5 += i9;
        }
        return view;
    }

    boolean b(View view, int i5) {
        this.f8173b.e(this.f8172a.c(), this.f8172a.d(), this.f8172a.b(view), this.f8172a.e(view));
        if (i5 == 0) {
            return false;
        }
        this.f8173b.d();
        this.f8173b.a(i5);
        return this.f8173b.b();
    }
}
