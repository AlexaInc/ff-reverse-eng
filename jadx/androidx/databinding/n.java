package androidx.databinding;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.c;
import androidx.databinding.g;
import androidx.databinding.i;
import androidx.databinding.j;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.AbstractC0527x;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC0521q;
import androidx.lifecycle.r;
import d0.AbstractC1452a;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class n extends androidx.databinding.a {

    /* renamed from: Z, reason: collision with root package name */
    private static final int f6381Z = 8;

    /* renamed from: X, reason: collision with root package name */
    protected boolean f6387X;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f6388b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6389c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6390d;

    /* renamed from: e, reason: collision with root package name */
    private o[] f6391e;

    /* renamed from: f, reason: collision with root package name */
    private final View f6392f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.databinding.c f6393g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6394h;

    /* renamed from: i, reason: collision with root package name */
    private Choreographer f6395i;

    /* renamed from: j, reason: collision with root package name */
    private final Choreographer.FrameCallback f6396j;

    /* renamed from: k, reason: collision with root package name */
    private Handler f6397k;

    /* renamed from: l, reason: collision with root package name */
    protected final DataBindingComponent f6398l;

    /* renamed from: v, reason: collision with root package name */
    private n f6399v;

    /* renamed from: w, reason: collision with root package name */
    private r f6400w;

    /* renamed from: x, reason: collision with root package name */
    private k f6401x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f6402y;

    /* renamed from: Y, reason: collision with root package name */
    static int f6379Y = Build.VERSION.SDK_INT;

    /* renamed from: W0, reason: collision with root package name */
    private static final boolean f6377W0 = true;

    /* renamed from: X0, reason: collision with root package name */
    private static final androidx.databinding.d f6378X0 = new a();

    /* renamed from: Y0, reason: collision with root package name */
    private static final androidx.databinding.d f6380Y0 = new b();

    /* renamed from: Z0, reason: collision with root package name */
    private static final androidx.databinding.d f6382Z0 = new c();

    /* renamed from: a1, reason: collision with root package name */
    private static final androidx.databinding.d f6383a1 = new d();

    /* renamed from: b1, reason: collision with root package name */
    private static final c.a f6384b1 = new e();

    /* renamed from: c1, reason: collision with root package name */
    private static final ReferenceQueue f6385c1 = new ReferenceQueue();

    /* renamed from: d1, reason: collision with root package name */
    private static final View.OnAttachStateChangeListener f6386d1 = new f();

    class a implements androidx.databinding.d {
        a() {
        }

        @Override // androidx.databinding.d
        public o a(n nVar, int i5, ReferenceQueue referenceQueue) {
            return new C0097n(nVar, i5, referenceQueue).f();
        }
    }

    class b implements androidx.databinding.d {
        b() {
        }

        @Override // androidx.databinding.d
        public o a(n nVar, int i5, ReferenceQueue referenceQueue) {
            return new l(nVar, i5, referenceQueue).e();
        }
    }

    class c implements androidx.databinding.d {
        c() {
        }

        @Override // androidx.databinding.d
        public o a(n nVar, int i5, ReferenceQueue referenceQueue) {
            return new m(nVar, i5, referenceQueue).e();
        }
    }

    class d implements androidx.databinding.d {
        d() {
        }

        @Override // androidx.databinding.d
        public o a(n nVar, int i5, ReferenceQueue referenceQueue) {
            return new j(nVar, i5, referenceQueue).g();
        }
    }

    class e extends c.a {
        e() {
        }

        @Override // androidx.databinding.c.a
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2, int i5, Object obj3) {
            android.support.v4.media.session.b.a(obj);
            b(null, (n) obj2, i5, (Void) obj3);
        }

        public void b(androidx.databinding.l lVar, n nVar, int i5, Void r42) {
            if (i5 == 1) {
                throw null;
            }
            if (i5 == 2) {
                throw null;
            }
            if (i5 == 3) {
                throw null;
            }
        }
    }

    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            n.B(view).f6388b.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                n.this.f6389c = false;
            }
            n.P();
            if (n.this.f6392f.isAttachedToWindow()) {
                n.this.z();
            } else {
                n.this.f6392f.removeOnAttachStateChangeListener(n.f6386d1);
                n.this.f6392f.addOnAttachStateChangeListener(n.f6386d1);
            }
        }
    }

    class h implements Choreographer.FrameCallback {
        h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j5) {
            n.this.f6388b.run();
        }
    }

    protected static class i {
    }

    private static class j implements androidx.databinding.k, B {

        /* renamed from: a, reason: collision with root package name */
        final o f6405a;

        /* renamed from: b, reason: collision with root package name */
        WeakReference f6406b = null;

        public j(n nVar, int i5, ReferenceQueue referenceQueue) {
            this.f6405a = new o(nVar, i5, this, referenceQueue);
        }

        private r f() {
            WeakReference weakReference = this.f6406b;
            if (weakReference == null) {
                return null;
            }
            return (r) weakReference.get();
        }

        @Override // androidx.databinding.k
        public void a(r rVar) {
            r f5 = f();
            AbstractC0527x abstractC0527x = (AbstractC0527x) this.f6405a.b();
            if (abstractC0527x != null) {
                if (f5 != null) {
                    abstractC0527x.n(this);
                }
                if (rVar != null) {
                    abstractC0527x.i(rVar, this);
                }
            }
            if (rVar != null) {
                this.f6406b = new WeakReference(rVar);
            }
        }

        @Override // androidx.lifecycle.B
        public void d(Object obj) {
            n a5 = this.f6405a.a();
            if (a5 != null) {
                o oVar = this.f6405a;
                a5.D(oVar.f6412b, oVar.b(), 0);
            }
        }

        @Override // androidx.databinding.k
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(AbstractC0527x abstractC0527x) {
            r f5 = f();
            if (f5 != null) {
                abstractC0527x.i(f5, this);
            }
        }

        public o g() {
            return this.f6405a;
        }

        @Override // androidx.databinding.k
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(AbstractC0527x abstractC0527x) {
            abstractC0527x.n(this);
        }
    }

    static class k implements InterfaceC0521q {

        /* renamed from: a, reason: collision with root package name */
        final WeakReference f6407a;

        /* synthetic */ k(n nVar, a aVar) {
            this(nVar);
        }

        @C(AbstractC0515k.a.ON_START)
        public void onStart() {
            n nVar = (n) this.f6407a.get();
            if (nVar != null) {
                nVar.z();
            }
        }

        private k(n nVar) {
            this.f6407a = new WeakReference(nVar);
        }
    }

    private static class l extends i.a implements androidx.databinding.k {

        /* renamed from: a, reason: collision with root package name */
        final o f6408a;

        public l(n nVar, int i5, ReferenceQueue referenceQueue) {
            this.f6408a = new o(nVar, i5, this, referenceQueue);
        }

        @Override // androidx.databinding.k
        public void a(r rVar) {
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void b(Object obj) {
            android.support.v4.media.session.b.a(obj);
            f(null);
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            d(null);
        }

        public void d(androidx.databinding.i iVar) {
            iVar.F1(this);
        }

        public o e() {
            return this.f6408a;
        }

        public void f(androidx.databinding.i iVar) {
            iVar.E(this);
        }
    }

    private static class m extends j.a implements androidx.databinding.k {

        /* renamed from: a, reason: collision with root package name */
        final o f6409a;

        public m(n nVar, int i5, ReferenceQueue referenceQueue) {
            this.f6409a = new o(nVar, i5, this, referenceQueue);
        }

        @Override // androidx.databinding.k
        public void a(r rVar) {
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void b(Object obj) {
            android.support.v4.media.session.b.a(obj);
            f(null);
        }

        @Override // androidx.databinding.k
        public /* bridge */ /* synthetic */ void c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            d(null);
        }

        public void d(androidx.databinding.j jVar) {
            jVar.a(this);
        }

        public o e() {
            return this.f6409a;
        }

        public void f(androidx.databinding.j jVar) {
            jVar.b(this);
        }
    }

    /* renamed from: androidx.databinding.n$n, reason: collision with other inner class name */
    private static class C0097n extends g.a implements androidx.databinding.k {

        /* renamed from: a, reason: collision with root package name */
        final o f6410a;

        public C0097n(n nVar, int i5, ReferenceQueue referenceQueue) {
            this.f6410a = new o(nVar, i5, this, referenceQueue);
        }

        @Override // androidx.databinding.k
        public void a(r rVar) {
        }

        @Override // androidx.databinding.g.a
        public void d(androidx.databinding.g gVar, int i5) {
            n a5 = this.f6410a.a();
            if (a5 != null && ((androidx.databinding.g) this.f6410a.b()) == gVar) {
                a5.D(this.f6410a.f6412b, gVar, i5);
            }
        }

        @Override // androidx.databinding.k
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(androidx.databinding.g gVar) {
            gVar.i(this);
        }

        public o f() {
            return this.f6410a;
        }

        @Override // androidx.databinding.k
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(androidx.databinding.g gVar) {
            gVar.l(this);
        }
    }

    protected n(DataBindingComponent dataBindingComponent, View view, int i5) {
        this.f6388b = new g();
        this.f6389c = false;
        this.f6390d = false;
        this.f6398l = dataBindingComponent;
        this.f6391e = new o[i5];
        this.f6392f = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f6377W0) {
            this.f6395i = Choreographer.getInstance();
            this.f6396j = new h();
        } else {
            this.f6396j = null;
            this.f6397k = new Handler(Looper.myLooper());
        }
    }

    static n B(View view) {
        if (view != null) {
            return (n) view.getTag(AbstractC1452a.f18356a);
        }
        return null;
    }

    protected static n F(LayoutInflater layoutInflater, int i5, ViewGroup viewGroup, boolean z5, Object obj) {
        return androidx.databinding.f.e(layoutInflater, i5, viewGroup, z5, v(obj));
    }

    private static boolean H(String str, int i5) {
        int length = str.length();
        if (length == i5) {
            return false;
        }
        while (i5 < length) {
            if (!Character.isDigit(str.charAt(i5))) {
                return false;
            }
            i5++;
        }
        return true;
    }

    private static void I(DataBindingComponent dataBindingComponent, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z5) {
        int id;
        int i5;
        if (B(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        int i6 = 0;
        boolean z6 = true;
        if (z5 && str != null && str.startsWith("layout")) {
            int lastIndexOf = str.lastIndexOf(95);
            if (lastIndexOf > 0) {
                int i7 = lastIndexOf + 1;
                if (H(str, i7)) {
                    int N5 = N(str, i7);
                    if (objArr[N5] == null) {
                        objArr[N5] = view;
                    }
                }
            }
            z6 = false;
        } else {
            if (str != null && str.startsWith("binding_")) {
                int N6 = N(str, f6381Z);
                if (objArr[N6] == null) {
                    objArr[N6] = view;
                }
            }
            z6 = false;
        }
        if (!z6 && (id = view.getId()) > 0 && sparseIntArray != null && (i5 = sparseIntArray.get(id, -1)) >= 0 && objArr[i5] == null) {
            objArr[i5] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (i6 < childCount) {
                DataBindingComponent dataBindingComponent2 = dataBindingComponent;
                Object[] objArr2 = objArr;
                i iVar2 = iVar;
                SparseIntArray sparseIntArray2 = sparseIntArray;
                I(dataBindingComponent2, viewGroup.getChildAt(i6), objArr2, iVar2, sparseIntArray2, false);
                i6++;
                dataBindingComponent = dataBindingComponent2;
                objArr = objArr2;
                iVar = iVar2;
                sparseIntArray = sparseIntArray2;
            }
        }
    }

    protected static Object[] J(DataBindingComponent dataBindingComponent, View view, int i5, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i5];
        I(dataBindingComponent, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    private static int N(String str, int i5) {
        int i6 = 0;
        while (i5 < str.length()) {
            i6 = (i6 * 10) + (str.charAt(i5) - '0');
            i5++;
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P() {
        while (true) {
            Reference poll = f6385c1.poll();
            if (poll == null) {
                return;
            }
            if (poll instanceof o) {
                ((o) poll).e();
            }
        }
    }

    protected static boolean U(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private static DataBindingComponent v(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof DataBindingComponent) {
            return (DataBindingComponent) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void y() {
        if (this.f6394h) {
            T();
            return;
        }
        if (E()) {
            this.f6394h = true;
            this.f6390d = false;
            androidx.databinding.c cVar = this.f6393g;
            if (cVar != null) {
                cVar.d(this, 1, null);
                if (this.f6390d) {
                    this.f6393g.d(this, 2, null);
                }
            }
            if (!this.f6390d) {
                w();
                androidx.databinding.c cVar2 = this.f6393g;
                if (cVar2 != null) {
                    cVar2.d(this, 3, null);
                }
            }
            this.f6394h = false;
        }
    }

    public View C() {
        return this.f6392f;
    }

    protected void D(int i5, Object obj, int i6) {
        if (this.f6402y || this.f6387X || !K(i5, obj, i6)) {
            return;
        }
        T();
    }

    public abstract boolean E();

    protected abstract boolean K(int i5, Object obj, int i6);

    protected void R(int i5, Object obj, androidx.databinding.d dVar) {
        if (obj == null) {
            return;
        }
        o oVar = this.f6391e[i5];
        if (oVar == null) {
            oVar = dVar.a(this, i5, f6385c1);
            this.f6391e[i5] = oVar;
            r rVar = this.f6400w;
            if (rVar != null) {
                oVar.c(rVar);
            }
        }
        oVar.d(obj);
    }

    protected void T() {
        n nVar = this.f6399v;
        if (nVar != null) {
            nVar.T();
            return;
        }
        r rVar = this.f6400w;
        if (rVar == null || rVar.getLifecycle().b().b(AbstractC0515k.b.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f6389c) {
                        return;
                    }
                    this.f6389c = true;
                    if (f6377W0) {
                        this.f6395i.postFrameCallback(this.f6396j);
                    } else {
                        this.f6397k.post(this.f6388b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void W(r rVar) {
        if (rVar instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        r rVar2 = this.f6400w;
        if (rVar2 == rVar) {
            return;
        }
        if (rVar2 != null) {
            rVar2.getLifecycle().d(this.f6401x);
        }
        this.f6400w = rVar;
        if (rVar != null) {
            if (this.f6401x == null) {
                this.f6401x = new k(this, null);
            }
            rVar.getLifecycle().a(this.f6401x);
        }
        for (o oVar : this.f6391e) {
            if (oVar != null) {
                oVar.c(rVar);
            }
        }
    }

    protected void Y(View view) {
        view.setTag(AbstractC1452a.f18356a, this);
    }

    protected boolean Z(int i5) {
        o oVar = this.f6391e[i5];
        if (oVar != null) {
            return oVar.e();
        }
        return false;
    }

    protected boolean d0(int i5, AbstractC0527x abstractC0527x) {
        this.f6402y = true;
        try {
            return f0(i5, abstractC0527x, f6383a1);
        } finally {
            this.f6402y = false;
        }
    }

    protected boolean f0(int i5, Object obj, androidx.databinding.d dVar) {
        if (obj == null) {
            return Z(i5);
        }
        o oVar = this.f6391e[i5];
        if (oVar == null) {
            R(i5, obj, dVar);
            return true;
        }
        if (oVar.b() == obj) {
            return false;
        }
        Z(i5);
        R(i5, obj, dVar);
        return true;
    }

    protected abstract void w();

    public void z() {
        n nVar = this.f6399v;
        if (nVar == null) {
            y();
        } else {
            nVar.z();
        }
    }

    protected n(Object obj, View view, int i5) {
        this(v(obj), view, i5);
    }
}
