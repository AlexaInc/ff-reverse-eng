package androidx.appcompat.widget;

import W.AbstractC0367h0;
import W.C0363f0;
import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.j;
import n.AbstractC2186a;
import n.AbstractC2190e;
import n.AbstractC2191f;
import n.AbstractC2193h;
import o.AbstractC2242a;
import s.C2351a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a0 implements D {

    /* renamed from: a, reason: collision with root package name */
    Toolbar f5197a;

    /* renamed from: b, reason: collision with root package name */
    private int f5198b;

    /* renamed from: c, reason: collision with root package name */
    private View f5199c;

    /* renamed from: d, reason: collision with root package name */
    private View f5200d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f5201e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f5202f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f5203g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5204h;

    /* renamed from: i, reason: collision with root package name */
    CharSequence f5205i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f5206j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f5207k;

    /* renamed from: l, reason: collision with root package name */
    Window.Callback f5208l;

    /* renamed from: m, reason: collision with root package name */
    boolean f5209m;

    /* renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f5210n;

    /* renamed from: o, reason: collision with root package name */
    private int f5211o;

    /* renamed from: p, reason: collision with root package name */
    private int f5212p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f5213q;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final C2351a f5214a;

        a() {
            this.f5214a = new C2351a(a0.this.f5197a.getContext(), 0, R.id.home, 0, 0, a0.this.f5205i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a0 a0Var = a0.this;
            Window.Callback callback = a0Var.f5208l;
            if (callback == null || !a0Var.f5209m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f5214a);
        }
    }

    class b extends AbstractC0367h0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f5216a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5217b;

        b(int i5) {
            this.f5217b = i5;
        }

        @Override // W.AbstractC0367h0, W.InterfaceC0365g0
        public void a(View view) {
            this.f5216a = true;
        }

        @Override // W.InterfaceC0365g0
        public void b(View view) {
            if (this.f5216a) {
                return;
            }
            a0.this.f5197a.setVisibility(this.f5217b);
        }

        @Override // W.AbstractC0367h0, W.InterfaceC0365g0
        public void c(View view) {
            a0.this.f5197a.setVisibility(0);
        }
    }

    public a0(Toolbar toolbar, boolean z5) {
        this(toolbar, z5, AbstractC2193h.f22073a, AbstractC2190e.f21998n);
    }

    private void D(CharSequence charSequence) {
        this.f5205i = charSequence;
        if ((this.f5198b & 8) != 0) {
            this.f5197a.setTitle(charSequence);
            if (this.f5204h) {
                W.X.r0(this.f5197a.getRootView(), charSequence);
            }
        }
    }

    private void E() {
        if ((this.f5198b & 4) != 0) {
            if (TextUtils.isEmpty(this.f5207k)) {
                this.f5197a.setNavigationContentDescription(this.f5212p);
            } else {
                this.f5197a.setNavigationContentDescription(this.f5207k);
            }
        }
    }

    private void F() {
        if ((this.f5198b & 4) == 0) {
            this.f5197a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f5197a;
        Drawable drawable = this.f5203g;
        if (drawable == null) {
            drawable = this.f5213q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void G() {
        Drawable drawable;
        int i5 = this.f5198b;
        if ((i5 & 2) == 0) {
            drawable = null;
        } else if ((i5 & 1) != 0) {
            drawable = this.f5202f;
            if (drawable == null) {
                drawable = this.f5201e;
            }
        } else {
            drawable = this.f5201e;
        }
        this.f5197a.setLogo(drawable);
    }

    private int u() {
        if (this.f5197a.getNavigationIcon() == null) {
            return 11;
        }
        this.f5213q = this.f5197a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f5203g = drawable;
        F();
    }

    public void B(CharSequence charSequence) {
        this.f5206j = charSequence;
        if ((this.f5198b & 8) != 0) {
            this.f5197a.setSubtitle(charSequence);
        }
    }

    public void C(CharSequence charSequence) {
        this.f5204h = true;
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.D
    public void a(Menu menu, j.a aVar) {
        if (this.f5210n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f5197a.getContext());
            this.f5210n = actionMenuPresenter;
            actionMenuPresenter.p(AbstractC2191f.f22033g);
        }
        this.f5210n.g(aVar);
        this.f5197a.M((androidx.appcompat.view.menu.e) menu, this.f5210n);
    }

    @Override // androidx.appcompat.widget.D
    public boolean b() {
        return this.f5197a.D();
    }

    @Override // androidx.appcompat.widget.D
    public void c() {
        this.f5209m = true;
    }

    @Override // androidx.appcompat.widget.D
    public void collapseActionView() {
        this.f5197a.e();
    }

    @Override // androidx.appcompat.widget.D
    public boolean d() {
        return this.f5197a.d();
    }

    @Override // androidx.appcompat.widget.D
    public boolean e() {
        return this.f5197a.C();
    }

    @Override // androidx.appcompat.widget.D
    public boolean f() {
        return this.f5197a.y();
    }

    @Override // androidx.appcompat.widget.D
    public boolean g() {
        return this.f5197a.R();
    }

    @Override // androidx.appcompat.widget.D
    public Context getContext() {
        return this.f5197a.getContext();
    }

    @Override // androidx.appcompat.widget.D
    public CharSequence getTitle() {
        return this.f5197a.getTitle();
    }

    @Override // androidx.appcompat.widget.D
    public void h() {
        this.f5197a.f();
    }

    @Override // androidx.appcompat.widget.D
    public void i(P p5) {
        View view = this.f5199c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f5197a;
            if (parent == toolbar) {
                toolbar.removeView(this.f5199c);
            }
        }
        this.f5199c = p5;
    }

    @Override // androidx.appcompat.widget.D
    public boolean j() {
        return this.f5197a.x();
    }

    @Override // androidx.appcompat.widget.D
    public void k(int i5) {
        View view;
        int i6 = this.f5198b ^ i5;
        this.f5198b = i5;
        if (i6 != 0) {
            if ((i6 & 4) != 0) {
                if ((i5 & 4) != 0) {
                    E();
                }
                F();
            }
            if ((i6 & 3) != 0) {
                G();
            }
            if ((i6 & 8) != 0) {
                if ((i5 & 8) != 0) {
                    this.f5197a.setTitle(this.f5205i);
                    this.f5197a.setSubtitle(this.f5206j);
                } else {
                    this.f5197a.setTitle((CharSequence) null);
                    this.f5197a.setSubtitle((CharSequence) null);
                }
            }
            if ((i6 & 16) == 0 || (view = this.f5200d) == null) {
                return;
            }
            if ((i5 & 16) != 0) {
                this.f5197a.addView(view);
            } else {
                this.f5197a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.D
    public void l(int i5) {
        x(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
    }

    @Override // androidx.appcompat.widget.D
    public int m() {
        return this.f5211o;
    }

    @Override // androidx.appcompat.widget.D
    public C0363f0 n(int i5, long j5) {
        return W.X.e(this.f5197a).b(i5 == 0 ? 1.0f : 0.0f).e(j5).g(new b(i5));
    }

    @Override // androidx.appcompat.widget.D
    public void o(int i5) {
        this.f5197a.setVisibility(i5);
    }

    @Override // androidx.appcompat.widget.D
    public void p(boolean z5) {
    }

    @Override // androidx.appcompat.widget.D
    public int q() {
        return this.f5198b;
    }

    @Override // androidx.appcompat.widget.D
    public void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.D
    public void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.D
    public void setIcon(int i5) {
        setIcon(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
    }

    @Override // androidx.appcompat.widget.D
    public void setWindowCallback(Window.Callback callback) {
        this.f5208l = callback;
    }

    @Override // androidx.appcompat.widget.D
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f5204h) {
            return;
        }
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.D
    public void t(boolean z5) {
        this.f5197a.setCollapsible(z5);
    }

    public void v(View view) {
        View view2 = this.f5200d;
        if (view2 != null && (this.f5198b & 16) != 0) {
            this.f5197a.removeView(view2);
        }
        this.f5200d = view;
        if (view == null || (this.f5198b & 16) == 0) {
            return;
        }
        this.f5197a.addView(view);
    }

    public void w(int i5) {
        if (i5 == this.f5212p) {
            return;
        }
        this.f5212p = i5;
        if (TextUtils.isEmpty(this.f5197a.getNavigationContentDescription())) {
            y(this.f5212p);
        }
    }

    public void x(Drawable drawable) {
        this.f5202f = drawable;
        G();
    }

    public void y(int i5) {
        z(i5 == 0 ? null : getContext().getString(i5));
    }

    public void z(CharSequence charSequence) {
        this.f5207k = charSequence;
        E();
    }

    public a0(Toolbar toolbar, boolean z5, int i5, int i6) {
        Drawable drawable;
        this.f5211o = 0;
        this.f5212p = 0;
        this.f5197a = toolbar;
        this.f5205i = toolbar.getTitle();
        this.f5206j = toolbar.getSubtitle();
        this.f5204h = this.f5205i != null;
        this.f5203g = toolbar.getNavigationIcon();
        W v5 = W.v(toolbar.getContext(), null, n.j.f22215a, AbstractC2186a.f21920c, 0);
        this.f5213q = v5.g(n.j.f22270l);
        if (z5) {
            CharSequence p5 = v5.p(n.j.f22300r);
            if (!TextUtils.isEmpty(p5)) {
                C(p5);
            }
            CharSequence p6 = v5.p(n.j.f22290p);
            if (!TextUtils.isEmpty(p6)) {
                B(p6);
            }
            Drawable g5 = v5.g(n.j.f22280n);
            if (g5 != null) {
                x(g5);
            }
            Drawable g6 = v5.g(n.j.f22275m);
            if (g6 != null) {
                setIcon(g6);
            }
            if (this.f5203g == null && (drawable = this.f5213q) != null) {
                A(drawable);
            }
            k(v5.k(n.j.f22250h, 0));
            int n5 = v5.n(n.j.f22245g, 0);
            if (n5 != 0) {
                v(LayoutInflater.from(this.f5197a.getContext()).inflate(n5, (ViewGroup) this.f5197a, false));
                k(this.f5198b | 16);
            }
            int m5 = v5.m(n.j.f22260j, 0);
            if (m5 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f5197a.getLayoutParams();
                layoutParams.height = m5;
                this.f5197a.setLayoutParams(layoutParams);
            }
            int e5 = v5.e(n.j.f22240f, -1);
            int e6 = v5.e(n.j.f22235e, -1);
            if (e5 >= 0 || e6 >= 0) {
                this.f5197a.L(Math.max(e5, 0), Math.max(e6, 0));
            }
            int n6 = v5.n(n.j.f22305s, 0);
            if (n6 != 0) {
                Toolbar toolbar2 = this.f5197a;
                toolbar2.O(toolbar2.getContext(), n6);
            }
            int n7 = v5.n(n.j.f22295q, 0);
            if (n7 != 0) {
                Toolbar toolbar3 = this.f5197a;
                toolbar3.N(toolbar3.getContext(), n7);
            }
            int n8 = v5.n(n.j.f22285o, 0);
            if (n8 != 0) {
                this.f5197a.setPopupTheme(n8);
            }
        } else {
            this.f5198b = u();
        }
        v5.x();
        w(i5);
        this.f5207k = this.f5197a.getNavigationContentDescription();
        this.f5197a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.D
    public void setIcon(Drawable drawable) {
        this.f5201e = drawable;
        G();
    }
}
