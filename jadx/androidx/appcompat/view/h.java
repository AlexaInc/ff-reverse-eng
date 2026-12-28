package androidx.appcompat.view;

import W.AbstractC0367h0;
import W.C0363f0;
import W.InterfaceC0365g0;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private Interpolator f4438c;

    /* renamed from: d, reason: collision with root package name */
    InterfaceC0365g0 f4439d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f4440e;

    /* renamed from: b, reason: collision with root package name */
    private long f4437b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final AbstractC0367h0 f4441f = new a();

    /* renamed from: a, reason: collision with root package name */
    final ArrayList f4436a = new ArrayList();

    class a extends AbstractC0367h0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4442a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f4443b = 0;

        a() {
        }

        @Override // W.InterfaceC0365g0
        public void b(View view) {
            int i5 = this.f4443b + 1;
            this.f4443b = i5;
            if (i5 == h.this.f4436a.size()) {
                InterfaceC0365g0 interfaceC0365g0 = h.this.f4439d;
                if (interfaceC0365g0 != null) {
                    interfaceC0365g0.b(null);
                }
                d();
            }
        }

        @Override // W.AbstractC0367h0, W.InterfaceC0365g0
        public void c(View view) {
            if (this.f4442a) {
                return;
            }
            this.f4442a = true;
            InterfaceC0365g0 interfaceC0365g0 = h.this.f4439d;
            if (interfaceC0365g0 != null) {
                interfaceC0365g0.c(null);
            }
        }

        void d() {
            this.f4443b = 0;
            this.f4442a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f4440e) {
            ArrayList arrayList = this.f4436a;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                ((C0363f0) obj).c();
            }
            this.f4440e = false;
        }
    }

    void b() {
        this.f4440e = false;
    }

    public h c(C0363f0 c0363f0) {
        if (!this.f4440e) {
            this.f4436a.add(c0363f0);
        }
        return this;
    }

    public h d(C0363f0 c0363f0, C0363f0 c0363f02) {
        this.f4436a.add(c0363f0);
        c0363f02.i(c0363f0.d());
        this.f4436a.add(c0363f02);
        return this;
    }

    public h e(long j5) {
        if (!this.f4440e) {
            this.f4437b = j5;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f4440e) {
            this.f4438c = interpolator;
        }
        return this;
    }

    public h g(InterfaceC0365g0 interfaceC0365g0) {
        if (!this.f4440e) {
            this.f4439d = interfaceC0365g0;
        }
        return this;
    }

    public void h() {
        if (this.f4440e) {
            return;
        }
        ArrayList arrayList = this.f4436a;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            C0363f0 c0363f0 = (C0363f0) obj;
            long j5 = this.f4437b;
            if (j5 >= 0) {
                c0363f0.e(j5);
            }
            Interpolator interpolator = this.f4438c;
            if (interpolator != null) {
                c0363f0.f(interpolator);
            }
            if (this.f4439d != null) {
                c0363f0.g(this.f4441f);
            }
            c0363f0.k();
        }
        this.f4440e = true;
    }
}
