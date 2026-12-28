package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.A;
import androidx.lifecycle.B;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.r;
import androidx.loader.app.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import t0.AbstractC2364a;
import v0.AbstractC2421b;
import y.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b extends androidx.loader.app.a {

    /* renamed from: c, reason: collision with root package name */
    static boolean f7390c;

    /* renamed from: a, reason: collision with root package name */
    private final r f7391a;

    /* renamed from: b, reason: collision with root package name */
    private final c f7392b;

    public static class a extends A implements AbstractC2421b.a {

        /* renamed from: l, reason: collision with root package name */
        private final int f7393l;

        /* renamed from: m, reason: collision with root package name */
        private final Bundle f7394m;

        /* renamed from: n, reason: collision with root package name */
        private final AbstractC2421b f7395n;

        /* renamed from: o, reason: collision with root package name */
        private r f7396o;

        /* renamed from: p, reason: collision with root package name */
        private C0111b f7397p;

        /* renamed from: q, reason: collision with root package name */
        private AbstractC2421b f7398q;

        a(int i5, Bundle bundle, AbstractC2421b abstractC2421b, AbstractC2421b abstractC2421b2) {
            this.f7393l = i5;
            this.f7394m = bundle;
            this.f7395n = abstractC2421b;
            this.f7398q = abstractC2421b2;
            abstractC2421b.r(i5, this);
        }

        @Override // v0.AbstractC2421b.a
        public void a(AbstractC2421b abstractC2421b, Object obj) {
            if (b.f7390c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                o(obj);
                return;
            }
            if (b.f7390c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            m(obj);
        }

        @Override // androidx.lifecycle.AbstractC0527x
        protected void k() {
            if (b.f7390c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f7395n.u();
        }

        @Override // androidx.lifecycle.AbstractC0527x
        protected void l() {
            if (b.f7390c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f7395n.v();
        }

        @Override // androidx.lifecycle.AbstractC0527x
        public void n(B b5) {
            super.n(b5);
            this.f7396o = null;
            this.f7397p = null;
        }

        @Override // androidx.lifecycle.A, androidx.lifecycle.AbstractC0527x
        public void o(Object obj) {
            super.o(obj);
            AbstractC2421b abstractC2421b = this.f7398q;
            if (abstractC2421b != null) {
                abstractC2421b.s();
                this.f7398q = null;
            }
        }

        AbstractC2421b p(boolean z5) {
            if (b.f7390c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f7395n.b();
            this.f7395n.a();
            C0111b c0111b = this.f7397p;
            if (c0111b != null) {
                n(c0111b);
                if (z5) {
                    c0111b.c();
                }
            }
            this.f7395n.w(this);
            if ((c0111b == null || c0111b.b()) && !z5) {
                return this.f7395n;
            }
            this.f7395n.s();
            return this.f7398q;
        }

        public void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f7393l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f7394m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f7395n);
            this.f7395n.g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f7397p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f7397p);
                this.f7397p.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(r().d(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        AbstractC2421b r() {
            return this.f7395n;
        }

        void s() {
            r rVar = this.f7396o;
            C0111b c0111b = this.f7397p;
            if (rVar == null || c0111b == null) {
                return;
            }
            super.n(c0111b);
            i(rVar, c0111b);
        }

        AbstractC2421b t(r rVar, a.InterfaceC0110a interfaceC0110a) {
            C0111b c0111b = new C0111b(this.f7395n, interfaceC0110a);
            i(rVar, c0111b);
            B b5 = this.f7397p;
            if (b5 != null) {
                n(b5);
            }
            this.f7396o = rVar;
            this.f7397p = c0111b;
            return this.f7395n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f7393l);
            sb.append(" : ");
            Class<?> cls = this.f7395n.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    static class C0111b implements B {

        /* renamed from: a, reason: collision with root package name */
        private final AbstractC2421b f7399a;

        /* renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0110a f7400b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f7401c = false;

        C0111b(AbstractC2421b abstractC2421b, a.InterfaceC0110a interfaceC0110a) {
            this.f7399a = abstractC2421b;
            this.f7400b = interfaceC0110a;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f7401c);
        }

        boolean b() {
            return this.f7401c;
        }

        void c() {
            if (this.f7401c) {
                if (b.f7390c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f7399a);
                }
                this.f7400b.c(this.f7399a);
            }
        }

        @Override // androidx.lifecycle.B
        public void d(Object obj) {
            if (b.f7390c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f7399a + ": " + this.f7399a.d(obj));
            }
            this.f7401c = true;
            this.f7400b.b(this.f7399a, obj);
        }

        public String toString() {
            return this.f7400b.toString();
        }
    }

    static class c extends V {

        /* renamed from: d, reason: collision with root package name */
        private static final X.c f7402d = new a();

        /* renamed from: b, reason: collision with root package name */
        private j f7403b = new j();

        /* renamed from: c, reason: collision with root package name */
        private boolean f7404c = false;

        static class a implements X.c {
            a() {
            }

            @Override // androidx.lifecycle.X.c
            public V a(Class cls) {
                return new c();
            }

            @Override // androidx.lifecycle.X.c
            public /* synthetic */ V b(Class cls, AbstractC2364a abstractC2364a) {
                return Y.c(this, cls, abstractC2364a);
            }

            @Override // androidx.lifecycle.X.c
            public /* synthetic */ V c(L7.b bVar, AbstractC2364a abstractC2364a) {
                return Y.a(this, bVar, abstractC2364a);
            }
        }

        c() {
        }

        static c g(a0 a0Var) {
            return (c) new X(a0Var, f7402d).b(c.class);
        }

        @Override // androidx.lifecycle.V
        protected void d() {
            super.d();
            int k5 = this.f7403b.k();
            for (int i5 = 0; i5 < k5; i5++) {
                ((a) this.f7403b.p(i5)).p(true);
            }
            this.f7403b.b();
        }

        public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f7403b.k() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i5 = 0; i5 < this.f7403b.k(); i5++) {
                    a aVar = (a) this.f7403b.p(i5);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f7403b.h(i5));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void f() {
            this.f7404c = false;
        }

        a h(int i5) {
            return (a) this.f7403b.d(i5);
        }

        boolean i() {
            return this.f7404c;
        }

        void j() {
            int k5 = this.f7403b.k();
            for (int i5 = 0; i5 < k5; i5++) {
                ((a) this.f7403b.p(i5)).s();
            }
        }

        void k(int i5, a aVar) {
            this.f7403b.j(i5, aVar);
        }

        void l() {
            this.f7404c = true;
        }
    }

    b(r rVar, a0 a0Var) {
        this.f7391a = rVar;
        this.f7392b = c.g(a0Var);
    }

    private AbstractC2421b e(int i5, Bundle bundle, a.InterfaceC0110a interfaceC0110a, AbstractC2421b abstractC2421b) {
        try {
            this.f7392b.l();
            AbstractC2421b a5 = interfaceC0110a.a(i5, bundle);
            if (a5 == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (a5.getClass().isMemberClass() && !Modifier.isStatic(a5.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + a5);
            }
            a aVar = new a(i5, bundle, a5, abstractC2421b);
            if (f7390c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f7392b.k(i5, aVar);
            this.f7392b.f();
            return aVar.t(this.f7391a, interfaceC0110a);
        } catch (Throwable th) {
            this.f7392b.f();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f7392b.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public AbstractC2421b c(int i5, Bundle bundle, a.InterfaceC0110a interfaceC0110a) {
        if (this.f7392b.i()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a h5 = this.f7392b.h(i5);
        if (f7390c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (h5 == null) {
            return e(i5, bundle, interfaceC0110a, null);
        }
        if (f7390c) {
            Log.v("LoaderManager", "  Re-using existing loader " + h5);
        }
        return h5.t(this.f7391a, interfaceC0110a);
    }

    @Override // androidx.loader.app.a
    public void d() {
        this.f7392b.j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.f7391a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
