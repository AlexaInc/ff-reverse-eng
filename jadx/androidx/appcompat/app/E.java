package androidx.appcompat.app;

import W.AbstractC0367h0;
import W.C0363f0;
import W.InterfaceC0365g0;
import W.InterfaceC0369i0;
import W.X;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import n.AbstractC2186a;
import n.AbstractC2191f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class E extends AbstractC0440a implements ActionBarOverlayLayout.d {

    /* renamed from: D, reason: collision with root package name */
    private static final Interpolator f4293D = new AccelerateInterpolator();

    /* renamed from: E, reason: collision with root package name */
    private static final Interpolator f4294E = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    Context f4298a;

    /* renamed from: b, reason: collision with root package name */
    private Context f4299b;

    /* renamed from: c, reason: collision with root package name */
    private Activity f4300c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f4301d;

    /* renamed from: e, reason: collision with root package name */
    ActionBarContainer f4302e;

    /* renamed from: f, reason: collision with root package name */
    androidx.appcompat.widget.D f4303f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContextView f4304g;

    /* renamed from: h, reason: collision with root package name */
    View f4305h;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4308k;

    /* renamed from: l, reason: collision with root package name */
    d f4309l;

    /* renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f4310m;

    /* renamed from: n, reason: collision with root package name */
    b.a f4311n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4312o;

    /* renamed from: q, reason: collision with root package name */
    private boolean f4314q;

    /* renamed from: t, reason: collision with root package name */
    boolean f4317t;

    /* renamed from: u, reason: collision with root package name */
    boolean f4318u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4319v;

    /* renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.h f4321x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f4322y;

    /* renamed from: z, reason: collision with root package name */
    boolean f4323z;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f4306i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private int f4307j = -1;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList f4313p = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    private int f4315r = 0;

    /* renamed from: s, reason: collision with root package name */
    boolean f4316s = true;

    /* renamed from: w, reason: collision with root package name */
    private boolean f4320w = true;

    /* renamed from: A, reason: collision with root package name */
    final InterfaceC0365g0 f4295A = new a();

    /* renamed from: B, reason: collision with root package name */
    final InterfaceC0365g0 f4296B = new b();

    /* renamed from: C, reason: collision with root package name */
    final InterfaceC0369i0 f4297C = new c();

    class a extends AbstractC0367h0 {
        a() {
        }

        @Override // W.InterfaceC0365g0
        public void b(View view) {
            View view2;
            E e5 = E.this;
            if (e5.f4316s && (view2 = e5.f4305h) != null) {
                view2.setTranslationY(0.0f);
                E.this.f4302e.setTranslationY(0.0f);
            }
            E.this.f4302e.setVisibility(8);
            E.this.f4302e.setTransitioning(false);
            E e6 = E.this;
            e6.f4321x = null;
            e6.x();
            ActionBarOverlayLayout actionBarOverlayLayout = E.this.f4301d;
            if (actionBarOverlayLayout != null) {
                X.l0(actionBarOverlayLayout);
            }
        }
    }

    class b extends AbstractC0367h0 {
        b() {
        }

        @Override // W.InterfaceC0365g0
        public void b(View view) {
            E e5 = E.this;
            e5.f4321x = null;
            e5.f4302e.requestLayout();
        }
    }

    class c implements InterfaceC0369i0 {
        c() {
        }

        @Override // W.InterfaceC0369i0
        public void a(View view) {
            ((View) E.this.f4302e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements e.a {

        /* renamed from: c, reason: collision with root package name */
        private final Context f4327c;

        /* renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.e f4328d;

        /* renamed from: e, reason: collision with root package name */
        private b.a f4329e;

        /* renamed from: f, reason: collision with root package name */
        private WeakReference f4330f;

        public d(Context context, b.a aVar) {
            this.f4327c = context;
            this.f4329e = aVar;
            androidx.appcompat.view.menu.e T5 = new androidx.appcompat.view.menu.e(context).T(1);
            this.f4328d = T5;
            T5.S(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            b.a aVar = this.f4329e;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f4329e == null) {
                return;
            }
            k();
            E.this.f4304g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            E e5 = E.this;
            if (e5.f4309l != this) {
                return;
            }
            if (E.w(e5.f4317t, e5.f4318u, false)) {
                this.f4329e.a(this);
            } else {
                E e6 = E.this;
                e6.f4310m = this;
                e6.f4311n = this.f4329e;
            }
            this.f4329e = null;
            E.this.v(false);
            E.this.f4304g.g();
            E e7 = E.this;
            e7.f4301d.setHideOnContentScrollEnabled(e7.f4323z);
            E.this.f4309l = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f4330f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f4328d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f4327c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return E.this.f4304g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return E.this.f4304g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (E.this.f4309l != this) {
                return;
            }
            this.f4328d.e0();
            try {
                this.f4329e.c(this, this.f4328d);
            } finally {
                this.f4328d.d0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return E.this.f4304g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            E.this.f4304g.setCustomView(view);
            this.f4330f = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i5) {
            o(E.this.f4298a.getResources().getString(i5));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            E.this.f4304g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i5) {
            r(E.this.f4298a.getResources().getString(i5));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            E.this.f4304g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z5) {
            super.s(z5);
            E.this.f4304g.setTitleOptional(z5);
        }

        public boolean t() {
            this.f4328d.e0();
            try {
                return this.f4329e.b(this, this.f4328d);
            } finally {
                this.f4328d.d0();
            }
        }
    }

    public E(Activity activity, boolean z5) {
        this.f4300c = activity;
        View decorView = activity.getWindow().getDecorView();
        D(decorView);
        if (z5) {
            return;
        }
        this.f4305h = decorView.findViewById(R.id.content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private androidx.appcompat.widget.D A(View view) {
        if (view instanceof androidx.appcompat.widget.D) {
            return (androidx.appcompat.widget.D) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void C() {
        if (this.f4319v) {
            this.f4319v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f4301d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            M(false);
        }
    }

    private void D(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(AbstractC2191f.f22042p);
        this.f4301d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f4303f = A(view.findViewById(AbstractC2191f.f22027a));
        this.f4304g = (ActionBarContextView) view.findViewById(AbstractC2191f.f22032f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(AbstractC2191f.f22029c);
        this.f4302e = actionBarContainer;
        androidx.appcompat.widget.D d5 = this.f4303f;
        if (d5 == null || this.f4304g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f4298a = d5.getContext();
        boolean z5 = (this.f4303f.q() & 4) != 0;
        if (z5) {
            this.f4308k = true;
        }
        androidx.appcompat.view.a b5 = androidx.appcompat.view.a.b(this.f4298a);
        J(b5.a() || z5);
        H(b5.e());
        TypedArray obtainStyledAttributes = this.f4298a.obtainStyledAttributes(null, n.j.f22215a, AbstractC2186a.f21920c, 0);
        if (obtainStyledAttributes.getBoolean(n.j.f22265k, false)) {
            I(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(n.j.f22255i, 0);
        if (dimensionPixelSize != 0) {
            G(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void H(boolean z5) {
        this.f4314q = z5;
        if (z5) {
            this.f4302e.setTabContainer(null);
            this.f4303f.i(null);
        } else {
            this.f4303f.i(null);
            this.f4302e.setTabContainer(null);
        }
        boolean z6 = false;
        boolean z7 = B() == 2;
        this.f4303f.t(!this.f4314q && z7);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4301d;
        if (!this.f4314q && z7) {
            z6 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z6);
    }

    private boolean K() {
        return this.f4302e.isLaidOut();
    }

    private void L() {
        if (this.f4319v) {
            return;
        }
        this.f4319v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4301d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        M(false);
    }

    private void M(boolean z5) {
        if (w(this.f4317t, this.f4318u, this.f4319v)) {
            if (this.f4320w) {
                return;
            }
            this.f4320w = true;
            z(z5);
            return;
        }
        if (this.f4320w) {
            this.f4320w = false;
            y(z5);
        }
    }

    static boolean w(boolean z5, boolean z6, boolean z7) {
        if (z7) {
            return true;
        }
        return (z5 || z6) ? false : true;
    }

    public int B() {
        return this.f4303f.m();
    }

    public void E(boolean z5) {
        F(z5 ? 4 : 0, 4);
    }

    public void F(int i5, int i6) {
        int q5 = this.f4303f.q();
        if ((i6 & 4) != 0) {
            this.f4308k = true;
        }
        this.f4303f.k((i5 & i6) | ((~i6) & q5));
    }

    public void G(float f5) {
        X.w0(this.f4302e, f5);
    }

    public void I(boolean z5) {
        if (z5 && !this.f4301d.x()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f4323z = z5;
        this.f4301d.setHideOnContentScrollEnabled(z5);
    }

    public void J(boolean z5) {
        this.f4303f.p(z5);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f4318u) {
            this.f4318u = false;
            M(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z5) {
        this.f4316s = z5;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f4318u) {
            return;
        }
        this.f4318u = true;
        M(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f4321x;
        if (hVar != null) {
            hVar.a();
            this.f4321x = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f(int i5) {
        this.f4315r = i5;
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public boolean h() {
        androidx.appcompat.widget.D d5 = this.f4303f;
        if (d5 == null || !d5.j()) {
            return false;
        }
        this.f4303f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public void i(boolean z5) {
        if (z5 == this.f4312o) {
            return;
        }
        this.f4312o = z5;
        if (this.f4313p.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f4313p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public int j() {
        return this.f4303f.q();
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public Context k() {
        if (this.f4299b == null) {
            TypedValue typedValue = new TypedValue();
            this.f4298a.getTheme().resolveAttribute(AbstractC2186a.f21922e, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                this.f4299b = new ContextThemeWrapper(this.f4298a, i5);
            } else {
                this.f4299b = this.f4298a;
            }
        }
        return this.f4299b;
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public void m(Configuration configuration) {
        H(androidx.appcompat.view.a.b(this.f4298a).e());
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public boolean o(int i5, KeyEvent keyEvent) {
        Menu e5;
        d dVar = this.f4309l;
        if (dVar == null || (e5 = dVar.e()) == null) {
            return false;
        }
        e5.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return e5.performShortcut(i5, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public void r(boolean z5) {
        if (this.f4308k) {
            return;
        }
        E(z5);
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public void s(boolean z5) {
        androidx.appcompat.view.h hVar;
        this.f4322y = z5;
        if (z5 || (hVar = this.f4321x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public void t(CharSequence charSequence) {
        this.f4303f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0440a
    public androidx.appcompat.view.b u(b.a aVar) {
        d dVar = this.f4309l;
        if (dVar != null) {
            dVar.c();
        }
        this.f4301d.setHideOnContentScrollEnabled(false);
        this.f4304g.k();
        d dVar2 = new d(this.f4304g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f4309l = dVar2;
        dVar2.k();
        this.f4304g.h(dVar2);
        v(true);
        return dVar2;
    }

    public void v(boolean z5) {
        C0363f0 n5;
        C0363f0 f5;
        if (z5) {
            L();
        } else {
            C();
        }
        if (!K()) {
            if (z5) {
                this.f4303f.o(4);
                this.f4304g.setVisibility(0);
                return;
            } else {
                this.f4303f.o(0);
                this.f4304g.setVisibility(8);
                return;
            }
        }
        if (z5) {
            f5 = this.f4303f.n(4, 100L);
            n5 = this.f4304g.f(0, 200L);
        } else {
            n5 = this.f4303f.n(0, 200L);
            f5 = this.f4304g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(f5, n5);
        hVar.h();
    }

    void x() {
        b.a aVar = this.f4311n;
        if (aVar != null) {
            aVar.a(this.f4310m);
            this.f4310m = null;
            this.f4311n = null;
        }
    }

    public void y(boolean z5) {
        View view;
        androidx.appcompat.view.h hVar = this.f4321x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f4315r != 0 || (!this.f4322y && !z5)) {
            this.f4295A.b(null);
            return;
        }
        this.f4302e.setAlpha(1.0f);
        this.f4302e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f5 = -this.f4302e.getHeight();
        if (z5) {
            this.f4302e.getLocationInWindow(new int[]{0, 0});
            f5 -= r5[1];
        }
        C0363f0 l5 = X.e(this.f4302e).l(f5);
        l5.j(this.f4297C);
        hVar2.c(l5);
        if (this.f4316s && (view = this.f4305h) != null) {
            hVar2.c(X.e(view).l(f5));
        }
        hVar2.f(f4293D);
        hVar2.e(250L);
        hVar2.g(this.f4295A);
        this.f4321x = hVar2;
        hVar2.h();
    }

    public void z(boolean z5) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f4321x;
        if (hVar != null) {
            hVar.a();
        }
        this.f4302e.setVisibility(0);
        if (this.f4315r == 0 && (this.f4322y || z5)) {
            this.f4302e.setTranslationY(0.0f);
            float f5 = -this.f4302e.getHeight();
            if (z5) {
                this.f4302e.getLocationInWindow(new int[]{0, 0});
                f5 -= r5[1];
            }
            this.f4302e.setTranslationY(f5);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            C0363f0 l5 = X.e(this.f4302e).l(0.0f);
            l5.j(this.f4297C);
            hVar2.c(l5);
            if (this.f4316s && (view2 = this.f4305h) != null) {
                view2.setTranslationY(f5);
                hVar2.c(X.e(this.f4305h).l(0.0f));
            }
            hVar2.f(f4294E);
            hVar2.e(250L);
            hVar2.g(this.f4296B);
            this.f4321x = hVar2;
            hVar2.h();
        } else {
            this.f4302e.setAlpha(1.0f);
            this.f4302e.setTranslationY(0.0f);
            if (this.f4316s && (view = this.f4305h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f4296B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f4301d;
        if (actionBarOverlayLayout != null) {
            X.l0(actionBarOverlayLayout);
        }
    }

    public E(Dialog dialog) {
        D(dialog.getWindow().getDecorView());
    }
}
