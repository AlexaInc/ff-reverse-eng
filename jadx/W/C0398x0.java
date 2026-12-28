package W;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: W.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0398x0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C0398x0 f3166b;

    /* renamed from: a, reason: collision with root package name */
    private final n f3167a;

    /* renamed from: W.x0$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static Field f3168a;

        /* renamed from: b, reason: collision with root package name */
        private static Field f3169b;

        /* renamed from: c, reason: collision with root package name */
        private static Field f3170c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f3171d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f3168a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f3169b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f3170c = declaredField3;
                declaredField3.setAccessible(true);
                f3171d = true;
            } catch (ReflectiveOperationException e5) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e5.getMessage(), e5);
            }
        }

        public static C0398x0 a(View view) {
            if (f3171d && view.isAttachedToWindow()) {
                try {
                    Object obj = f3168a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f3169b.get(obj);
                        Rect rect2 = (Rect) f3170c.get(obj);
                        if (rect != null && rect2 != null) {
                            C0398x0 a5 = new b().c(M.b.c(rect)).d(M.b.c(rect2)).a();
                            a5.r(a5);
                            a5.d(view.getRootView());
                            return a5;
                        }
                    }
                } catch (IllegalAccessException e5) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e5.getMessage(), e5);
                }
            }
            return null;
        }
    }

    /* renamed from: W.x0$e */
    private static class e extends d {
        e() {
        }

        @Override // W.C0398x0.g
        void c(int i5, M.b bVar) {
            this.f3179c.setInsets(p.a(i5), bVar.e());
        }

        e(C0398x0 c0398x0) {
            super(c0398x0);
        }
    }

    /* renamed from: W.x0$f */
    private static class f extends e {
        f() {
        }

        @Override // W.C0398x0.e, W.C0398x0.g
        void c(int i5, M.b bVar) {
            this.f3179c.setInsets(q.a(i5), bVar.e());
        }

        f(C0398x0 c0398x0) {
            super(c0398x0);
        }
    }

    /* renamed from: W.x0$g */
    private static class g {

        /* renamed from: a, reason: collision with root package name */
        private final C0398x0 f3180a;

        /* renamed from: b, reason: collision with root package name */
        M.b[] f3181b;

        g() {
            this(new C0398x0((C0398x0) null));
        }

        protected final void a() {
            M.b[] bVarArr = this.f3181b;
            if (bVarArr != null) {
                M.b bVar = bVarArr[o.b(1)];
                M.b bVar2 = this.f3181b[o.b(2)];
                if (bVar2 == null) {
                    bVar2 = this.f3180a.f(2);
                }
                if (bVar == null) {
                    bVar = this.f3180a.f(1);
                }
                g(M.b.a(bVar, bVar2));
                M.b bVar3 = this.f3181b[o.b(16)];
                if (bVar3 != null) {
                    f(bVar3);
                }
                M.b bVar4 = this.f3181b[o.b(32)];
                if (bVar4 != null) {
                    d(bVar4);
                }
                M.b bVar5 = this.f3181b[o.b(64)];
                if (bVar5 != null) {
                    h(bVar5);
                }
            }
        }

        abstract C0398x0 b();

        void c(int i5, M.b bVar) {
            if (this.f3181b == null) {
                this.f3181b = new M.b[10];
            }
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) != 0) {
                    this.f3181b[o.b(i6)] = bVar;
                }
            }
        }

        abstract void e(M.b bVar);

        abstract void g(M.b bVar);

        g(C0398x0 c0398x0) {
            this.f3180a = c0398x0;
        }

        void d(M.b bVar) {
        }

        void f(M.b bVar) {
        }

        void h(M.b bVar) {
        }
    }

    /* renamed from: W.x0$j */
    private static class j extends i {
        j(C0398x0 c0398x0, WindowInsets windowInsets) {
            super(c0398x0, windowInsets);
        }

        @Override // W.C0398x0.n
        C0398x0 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.f3187c.consumeDisplayCutout();
            return C0398x0.v(consumeDisplayCutout);
        }

        @Override // W.C0398x0.h, W.C0398x0.n
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Objects.equals(this.f3187c, jVar.f3187c) && Objects.equals(this.f3191g, jVar.f3191g) && h.z(this.f3192h, jVar.f3192h);
        }

        @Override // W.C0398x0.n
        r f() {
            DisplayCutout displayCutout;
            displayCutout = this.f3187c.getDisplayCutout();
            return r.e(displayCutout);
        }

        @Override // W.C0398x0.n
        public int hashCode() {
            return this.f3187c.hashCode();
        }

        j(C0398x0 c0398x0, j jVar) {
            super(c0398x0, jVar);
        }
    }

    /* renamed from: W.x0$l */
    private static class l extends k {

        /* renamed from: r, reason: collision with root package name */
        static final C0398x0 f3197r;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f3197r = C0398x0.v(windowInsets);
        }

        l(C0398x0 c0398x0, WindowInsets windowInsets) {
            super(c0398x0, windowInsets);
        }

        @Override // W.C0398x0.h, W.C0398x0.n
        public M.b g(int i5) {
            Insets insets;
            insets = this.f3187c.getInsets(p.a(i5));
            return M.b.d(insets);
        }

        l(C0398x0 c0398x0, l lVar) {
            super(c0398x0, lVar);
        }

        @Override // W.C0398x0.h, W.C0398x0.n
        final void d(View view) {
        }
    }

    /* renamed from: W.x0$m */
    private static class m extends l {

        /* renamed from: s, reason: collision with root package name */
        static final C0398x0 f3198s;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f3198s = C0398x0.v(windowInsets);
        }

        m(C0398x0 c0398x0, WindowInsets windowInsets) {
            super(c0398x0, windowInsets);
        }

        @Override // W.C0398x0.l, W.C0398x0.h, W.C0398x0.n
        public M.b g(int i5) {
            Insets insets;
            insets = this.f3187c.getInsets(q.a(i5));
            return M.b.d(insets);
        }

        m(C0398x0 c0398x0, m mVar) {
            super(c0398x0, mVar);
        }
    }

    /* renamed from: W.x0$o */
    public static final class o {
        public static int a() {
            return 8;
        }

        static int b(int i5) {
            if (i5 == 1) {
                return 0;
            }
            if (i5 == 2) {
                return 1;
            }
            if (i5 == 4) {
                return 2;
            }
            if (i5 == 8) {
                return 3;
            }
            if (i5 == 16) {
                return 4;
            }
            if (i5 == 32) {
                return 5;
            }
            if (i5 == 64) {
                return 6;
            }
            if (i5 == 128) {
                return 7;
            }
            if (i5 == 256) {
                return 8;
            }
            if (i5 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i5);
        }

        public static int c() {
            return 32;
        }

        public static int d() {
            return 519;
        }
    }

    /* renamed from: W.x0$p */
    private static final class p {
        static int a(int i5) {
            int statusBars;
            int i6 = 0;
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i5 & i7) != 0) {
                    if (i7 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i7 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i7 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i7 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i7 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i7 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i7 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i7 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i6 |= statusBars;
                }
            }
            return i6;
        }
    }

    /* renamed from: W.x0$q */
    private static final class q {
        static int a(int i5) {
            int statusBars;
            int i6 = 0;
            for (int i7 = 1; i7 <= 512; i7 <<= 1) {
                if ((i5 & i7) != 0) {
                    if (i7 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i7 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i7 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i7 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i7 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i7 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i7 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i7 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    } else if (i7 == 512) {
                        statusBars = WindowInsets.Type.systemOverlays();
                    }
                    i6 |= statusBars;
                }
            }
            return i6;
        }
    }

    static {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            f3166b = m.f3198s;
        } else if (i5 >= 30) {
            f3166b = l.f3197r;
        } else {
            f3166b = n.f3199b;
        }
    }

    private C0398x0(WindowInsets windowInsets) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            this.f3167a = new m(this, windowInsets);
            return;
        }
        if (i5 >= 30) {
            this.f3167a = new l(this, windowInsets);
            return;
        }
        if (i5 >= 29) {
            this.f3167a = new k(this, windowInsets);
        } else if (i5 >= 28) {
            this.f3167a = new j(this, windowInsets);
        } else {
            this.f3167a = new i(this, windowInsets);
        }
    }

    static M.b m(M.b bVar, int i5, int i6, int i7, int i8) {
        int max = Math.max(0, bVar.f1269a - i5);
        int max2 = Math.max(0, bVar.f1270b - i6);
        int max3 = Math.max(0, bVar.f1271c - i7);
        int max4 = Math.max(0, bVar.f1272d - i8);
        return (max == i5 && max2 == i6 && max3 == i7 && max4 == i8) ? bVar : M.b.b(max, max2, max3, max4);
    }

    public static C0398x0 v(WindowInsets windowInsets) {
        return w(windowInsets, null);
    }

    public static C0398x0 w(WindowInsets windowInsets, View view) {
        C0398x0 c0398x0 = new C0398x0((WindowInsets) V.g.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c0398x0.r(X.I(view));
            c0398x0.d(view.getRootView());
            c0398x0.t(view.getWindowSystemUiVisibility());
        }
        return c0398x0;
    }

    public C0398x0 a() {
        return this.f3167a.a();
    }

    public C0398x0 b() {
        return this.f3167a.b();
    }

    public C0398x0 c() {
        return this.f3167a.c();
    }

    void d(View view) {
        this.f3167a.d(view);
    }

    public r e() {
        return this.f3167a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0398x0) {
            return V.b.a(this.f3167a, ((C0398x0) obj).f3167a);
        }
        return false;
    }

    public M.b f(int i5) {
        return this.f3167a.g(i5);
    }

    public M.b g() {
        return this.f3167a.i();
    }

    public int h() {
        return this.f3167a.k().f1272d;
    }

    public int hashCode() {
        n nVar = this.f3167a;
        if (nVar == null) {
            return 0;
        }
        return nVar.hashCode();
    }

    public int i() {
        return this.f3167a.k().f1269a;
    }

    public int j() {
        return this.f3167a.k().f1271c;
    }

    public int k() {
        return this.f3167a.k().f1270b;
    }

    public C0398x0 l(int i5, int i6, int i7, int i8) {
        return this.f3167a.m(i5, i6, i7, i8);
    }

    public boolean n() {
        return this.f3167a.n();
    }

    public C0398x0 o(int i5, int i6, int i7, int i8) {
        return new b(this).d(M.b.b(i5, i6, i7, i8)).a();
    }

    void p(M.b[] bVarArr) {
        this.f3167a.p(bVarArr);
    }

    void q(M.b bVar) {
        this.f3167a.q(bVar);
    }

    void r(C0398x0 c0398x0) {
        this.f3167a.r(c0398x0);
    }

    void s(M.b bVar) {
        this.f3167a.s(bVar);
    }

    void t(int i5) {
        this.f3167a.t(i5);
    }

    public WindowInsets u() {
        n nVar = this.f3167a;
        if (nVar instanceof h) {
            return ((h) nVar).f3187c;
        }
        return null;
    }

    /* renamed from: W.x0$c */
    private static class c extends g {

        /* renamed from: e, reason: collision with root package name */
        private static Field f3173e;

        /* renamed from: f, reason: collision with root package name */
        private static boolean f3174f;

        /* renamed from: g, reason: collision with root package name */
        private static Constructor f3175g;

        /* renamed from: h, reason: collision with root package name */
        private static boolean f3176h;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsets f3177c;

        /* renamed from: d, reason: collision with root package name */
        private M.b f3178d;

        c() {
            this.f3177c = i();
        }

        private static WindowInsets i() {
            if (!f3174f) {
                try {
                    f3173e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
                }
                f3174f = true;
            }
            Field field = f3173e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e6);
                }
            }
            if (!f3176h) {
                try {
                    f3175g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
                }
                f3176h = true;
            }
            Constructor constructor = f3175g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e8);
                }
            }
            return null;
        }

        @Override // W.C0398x0.g
        C0398x0 b() {
            a();
            C0398x0 v5 = C0398x0.v(this.f3177c);
            v5.p(this.f3181b);
            v5.s(this.f3178d);
            return v5;
        }

        @Override // W.C0398x0.g
        void e(M.b bVar) {
            this.f3178d = bVar;
        }

        @Override // W.C0398x0.g
        void g(M.b bVar) {
            WindowInsets windowInsets = this.f3177c;
            if (windowInsets != null) {
                this.f3177c = windowInsets.replaceSystemWindowInsets(bVar.f1269a, bVar.f1270b, bVar.f1271c, bVar.f1272d);
            }
        }

        c(C0398x0 c0398x0) {
            super(c0398x0);
            this.f3177c = c0398x0.u();
        }
    }

    /* renamed from: W.x0$d */
    private static class d extends g {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f3179c;

        d() {
            this.f3179c = F0.a();
        }

        @Override // W.C0398x0.g
        C0398x0 b() {
            WindowInsets build;
            a();
            build = this.f3179c.build();
            C0398x0 v5 = C0398x0.v(build);
            v5.p(this.f3181b);
            return v5;
        }

        @Override // W.C0398x0.g
        void d(M.b bVar) {
            this.f3179c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // W.C0398x0.g
        void e(M.b bVar) {
            this.f3179c.setStableInsets(bVar.e());
        }

        @Override // W.C0398x0.g
        void f(M.b bVar) {
            this.f3179c.setSystemGestureInsets(bVar.e());
        }

        @Override // W.C0398x0.g
        void g(M.b bVar) {
            this.f3179c.setSystemWindowInsets(bVar.e());
        }

        @Override // W.C0398x0.g
        void h(M.b bVar) {
            this.f3179c.setTappableElementInsets(bVar.e());
        }

        d(C0398x0 c0398x0) {
            super(c0398x0);
            WindowInsets.Builder a5;
            WindowInsets u5 = c0398x0.u();
            if (u5 != null) {
                a5 = E0.a(u5);
            } else {
                a5 = F0.a();
            }
            this.f3179c = a5;
        }
    }

    /* renamed from: W.x0$i */
    private static class i extends h {

        /* renamed from: n, reason: collision with root package name */
        private M.b f3193n;

        i(C0398x0 c0398x0, WindowInsets windowInsets) {
            super(c0398x0, windowInsets);
            this.f3193n = null;
        }

        @Override // W.C0398x0.n
        C0398x0 b() {
            return C0398x0.v(this.f3187c.consumeStableInsets());
        }

        @Override // W.C0398x0.n
        C0398x0 c() {
            return C0398x0.v(this.f3187c.consumeSystemWindowInsets());
        }

        @Override // W.C0398x0.n
        final M.b i() {
            if (this.f3193n == null) {
                this.f3193n = M.b.b(this.f3187c.getStableInsetLeft(), this.f3187c.getStableInsetTop(), this.f3187c.getStableInsetRight(), this.f3187c.getStableInsetBottom());
            }
            return this.f3193n;
        }

        @Override // W.C0398x0.n
        boolean n() {
            return this.f3187c.isConsumed();
        }

        @Override // W.C0398x0.n
        public void s(M.b bVar) {
            this.f3193n = bVar;
        }

        i(C0398x0 c0398x0, i iVar) {
            super(c0398x0, iVar);
            this.f3193n = null;
            this.f3193n = iVar.f3193n;
        }
    }

    /* renamed from: W.x0$h */
    private static class h extends n {

        /* renamed from: i, reason: collision with root package name */
        private static boolean f3182i;

        /* renamed from: j, reason: collision with root package name */
        private static Method f3183j;

        /* renamed from: k, reason: collision with root package name */
        private static Class f3184k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f3185l;

        /* renamed from: m, reason: collision with root package name */
        private static Field f3186m;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f3187c;

        /* renamed from: d, reason: collision with root package name */
        private M.b[] f3188d;

        /* renamed from: e, reason: collision with root package name */
        private M.b f3189e;

        /* renamed from: f, reason: collision with root package name */
        private C0398x0 f3190f;

        /* renamed from: g, reason: collision with root package name */
        M.b f3191g;

        /* renamed from: h, reason: collision with root package name */
        int f3192h;

        h(C0398x0 c0398x0, WindowInsets windowInsets) {
            super(c0398x0);
            this.f3189e = null;
            this.f3187c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private M.b u(int i5, boolean z5) {
            M.b bVar = M.b.f1268e;
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) != 0) {
                    bVar = M.b.a(bVar, v(i6, z5));
                }
            }
            return bVar;
        }

        private M.b w() {
            C0398x0 c0398x0 = this.f3190f;
            return c0398x0 != null ? c0398x0.g() : M.b.f1268e;
        }

        private M.b x(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f3182i) {
                y();
            }
            Method method = f3183j;
            if (method != null && f3184k != null && f3185l != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f3185l.get(f3186m.get(invoke));
                    if (rect != null) {
                        return M.b.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e5) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void y() {
            try {
                f3183j = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3184k = cls;
                f3185l = cls.getDeclaredField("mVisibleInsets");
                f3186m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f3185l.setAccessible(true);
                f3186m.setAccessible(true);
            } catch (ReflectiveOperationException e5) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
            }
            f3182i = true;
        }

        static boolean z(int i5, int i6) {
            return (i5 & 6) == (i6 & 6);
        }

        @Override // W.C0398x0.n
        void d(View view) {
            M.b x5 = x(view);
            if (x5 == null) {
                x5 = M.b.f1268e;
            }
            q(x5);
        }

        @Override // W.C0398x0.n
        void e(C0398x0 c0398x0) {
            c0398x0.r(this.f3190f);
            c0398x0.q(this.f3191g);
            c0398x0.t(this.f3192h);
        }

        @Override // W.C0398x0.n
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f3191g, hVar.f3191g) && z(this.f3192h, hVar.f3192h);
        }

        @Override // W.C0398x0.n
        public M.b g(int i5) {
            return u(i5, false);
        }

        @Override // W.C0398x0.n
        final M.b k() {
            if (this.f3189e == null) {
                this.f3189e = M.b.b(this.f3187c.getSystemWindowInsetLeft(), this.f3187c.getSystemWindowInsetTop(), this.f3187c.getSystemWindowInsetRight(), this.f3187c.getSystemWindowInsetBottom());
            }
            return this.f3189e;
        }

        @Override // W.C0398x0.n
        C0398x0 m(int i5, int i6, int i7, int i8) {
            b bVar = new b(C0398x0.v(this.f3187c));
            bVar.d(C0398x0.m(k(), i5, i6, i7, i8));
            bVar.c(C0398x0.m(i(), i5, i6, i7, i8));
            return bVar.a();
        }

        @Override // W.C0398x0.n
        boolean o() {
            return this.f3187c.isRound();
        }

        @Override // W.C0398x0.n
        public void p(M.b[] bVarArr) {
            this.f3188d = bVarArr;
        }

        @Override // W.C0398x0.n
        void q(M.b bVar) {
            this.f3191g = bVar;
        }

        @Override // W.C0398x0.n
        void r(C0398x0 c0398x0) {
            this.f3190f = c0398x0;
        }

        @Override // W.C0398x0.n
        void t(int i5) {
            this.f3192h = i5;
        }

        protected M.b v(int i5, boolean z5) {
            M.b g5;
            int i6;
            if (i5 == 1) {
                return z5 ? M.b.b(0, Math.max(w().f1270b, k().f1270b), 0, 0) : (this.f3192h & 4) != 0 ? M.b.f1268e : M.b.b(0, k().f1270b, 0, 0);
            }
            if (i5 == 2) {
                if (z5) {
                    M.b w5 = w();
                    M.b i7 = i();
                    return M.b.b(Math.max(w5.f1269a, i7.f1269a), 0, Math.max(w5.f1271c, i7.f1271c), Math.max(w5.f1272d, i7.f1272d));
                }
                if ((this.f3192h & 2) != 0) {
                    return M.b.f1268e;
                }
                M.b k5 = k();
                C0398x0 c0398x0 = this.f3190f;
                g5 = c0398x0 != null ? c0398x0.g() : null;
                int i8 = k5.f1272d;
                if (g5 != null) {
                    i8 = Math.min(i8, g5.f1272d);
                }
                return M.b.b(k5.f1269a, 0, k5.f1271c, i8);
            }
            if (i5 != 8) {
                if (i5 == 16) {
                    return j();
                }
                if (i5 == 32) {
                    return h();
                }
                if (i5 == 64) {
                    return l();
                }
                if (i5 != 128) {
                    return M.b.f1268e;
                }
                C0398x0 c0398x02 = this.f3190f;
                r e5 = c0398x02 != null ? c0398x02.e() : f();
                return e5 != null ? M.b.b(e5.b(), e5.d(), e5.c(), e5.a()) : M.b.f1268e;
            }
            M.b[] bVarArr = this.f3188d;
            g5 = bVarArr != null ? bVarArr[o.b(8)] : null;
            if (g5 != null) {
                return g5;
            }
            M.b k6 = k();
            M.b w6 = w();
            int i9 = k6.f1272d;
            if (i9 > w6.f1272d) {
                return M.b.b(0, 0, 0, i9);
            }
            M.b bVar = this.f3191g;
            return (bVar == null || bVar.equals(M.b.f1268e) || (i6 = this.f3191g.f1272d) <= w6.f1272d) ? M.b.f1268e : M.b.b(0, 0, 0, i6);
        }

        h(C0398x0 c0398x0, h hVar) {
            this(c0398x0, new WindowInsets(hVar.f3187c));
        }
    }

    /* renamed from: W.x0$k */
    private static class k extends j {

        /* renamed from: o, reason: collision with root package name */
        private M.b f3194o;

        /* renamed from: p, reason: collision with root package name */
        private M.b f3195p;

        /* renamed from: q, reason: collision with root package name */
        private M.b f3196q;

        k(C0398x0 c0398x0, WindowInsets windowInsets) {
            super(c0398x0, windowInsets);
            this.f3194o = null;
            this.f3195p = null;
            this.f3196q = null;
        }

        @Override // W.C0398x0.n
        M.b h() {
            Insets mandatorySystemGestureInsets;
            if (this.f3195p == null) {
                mandatorySystemGestureInsets = this.f3187c.getMandatorySystemGestureInsets();
                this.f3195p = M.b.d(mandatorySystemGestureInsets);
            }
            return this.f3195p;
        }

        @Override // W.C0398x0.n
        M.b j() {
            Insets systemGestureInsets;
            if (this.f3194o == null) {
                systemGestureInsets = this.f3187c.getSystemGestureInsets();
                this.f3194o = M.b.d(systemGestureInsets);
            }
            return this.f3194o;
        }

        @Override // W.C0398x0.n
        M.b l() {
            Insets tappableElementInsets;
            if (this.f3196q == null) {
                tappableElementInsets = this.f3187c.getTappableElementInsets();
                this.f3196q = M.b.d(tappableElementInsets);
            }
            return this.f3196q;
        }

        @Override // W.C0398x0.h, W.C0398x0.n
        C0398x0 m(int i5, int i6, int i7, int i8) {
            WindowInsets inset;
            inset = this.f3187c.inset(i5, i6, i7, i8);
            return C0398x0.v(inset);
        }

        k(C0398x0 c0398x0, k kVar) {
            super(c0398x0, kVar);
            this.f3194o = null;
            this.f3195p = null;
            this.f3196q = null;
        }

        @Override // W.C0398x0.i, W.C0398x0.n
        public void s(M.b bVar) {
        }
    }

    /* renamed from: W.x0$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final g f3172a;

        public b() {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34) {
                this.f3172a = new f();
                return;
            }
            if (i5 >= 30) {
                this.f3172a = new e();
            } else if (i5 >= 29) {
                this.f3172a = new d();
            } else {
                this.f3172a = new c();
            }
        }

        public C0398x0 a() {
            return this.f3172a.b();
        }

        public b b(int i5, M.b bVar) {
            this.f3172a.c(i5, bVar);
            return this;
        }

        public b c(M.b bVar) {
            this.f3172a.e(bVar);
            return this;
        }

        public b d(M.b bVar) {
            this.f3172a.g(bVar);
            return this;
        }

        public b(C0398x0 c0398x0) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34) {
                this.f3172a = new f(c0398x0);
                return;
            }
            if (i5 >= 30) {
                this.f3172a = new e(c0398x0);
            } else if (i5 >= 29) {
                this.f3172a = new d(c0398x0);
            } else {
                this.f3172a = new c(c0398x0);
            }
        }
    }

    public C0398x0(C0398x0 c0398x0) {
        if (c0398x0 != null) {
            n nVar = c0398x0.f3167a;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 34 && (nVar instanceof m)) {
                this.f3167a = new m(this, (m) nVar);
            } else if (i5 >= 30 && (nVar instanceof l)) {
                this.f3167a = new l(this, (l) nVar);
            } else if (i5 >= 29 && (nVar instanceof k)) {
                this.f3167a = new k(this, (k) nVar);
            } else if (i5 >= 28 && (nVar instanceof j)) {
                this.f3167a = new j(this, (j) nVar);
            } else if (nVar instanceof i) {
                this.f3167a = new i(this, (i) nVar);
            } else if (nVar instanceof h) {
                this.f3167a = new h(this, (h) nVar);
            } else {
                this.f3167a = new n(this);
            }
            nVar.e(this);
            return;
        }
        this.f3167a = new n(this);
    }

    /* renamed from: W.x0$n */
    private static class n {

        /* renamed from: b, reason: collision with root package name */
        static final C0398x0 f3199b = new b().a().a().b().c();

        /* renamed from: a, reason: collision with root package name */
        final C0398x0 f3200a;

        n(C0398x0 c0398x0) {
            this.f3200a = c0398x0;
        }

        C0398x0 a() {
            return this.f3200a;
        }

        C0398x0 b() {
            return this.f3200a;
        }

        C0398x0 c() {
            return this.f3200a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return o() == nVar.o() && n() == nVar.n() && V.b.a(k(), nVar.k()) && V.b.a(i(), nVar.i()) && V.b.a(f(), nVar.f());
        }

        r f() {
            return null;
        }

        M.b g(int i5) {
            return M.b.f1268e;
        }

        M.b h() {
            return k();
        }

        public int hashCode() {
            return V.b.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        M.b i() {
            return M.b.f1268e;
        }

        M.b j() {
            return k();
        }

        M.b k() {
            return M.b.f1268e;
        }

        M.b l() {
            return k();
        }

        C0398x0 m(int i5, int i6, int i7, int i8) {
            return f3199b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        void d(View view) {
        }

        void e(C0398x0 c0398x0) {
        }

        public void p(M.b[] bVarArr) {
        }

        void q(M.b bVar) {
        }

        void r(C0398x0 c0398x0) {
        }

        public void s(M.b bVar) {
        }

        void t(int i5) {
        }
    }
}
