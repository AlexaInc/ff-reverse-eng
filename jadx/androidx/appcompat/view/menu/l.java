package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.L;
import n.AbstractC2189d;
import n.AbstractC2192g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l extends h implements View.OnKeyListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener, j {

    /* renamed from: Y0, reason: collision with root package name */
    private static final int f4619Y0 = AbstractC2192g.f22065m;

    /* renamed from: X, reason: collision with root package name */
    private boolean f4621X;

    /* renamed from: X0, reason: collision with root package name */
    private boolean f4622X0;

    /* renamed from: Y, reason: collision with root package name */
    private boolean f4623Y;

    /* renamed from: Z, reason: collision with root package name */
    private int f4624Z;

    /* renamed from: b, reason: collision with root package name */
    private final Context f4625b;

    /* renamed from: c, reason: collision with root package name */
    private final e f4626c;

    /* renamed from: d, reason: collision with root package name */
    private final d f4627d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f4628e;

    /* renamed from: f, reason: collision with root package name */
    private final int f4629f;

    /* renamed from: g, reason: collision with root package name */
    private final int f4630g;

    /* renamed from: h, reason: collision with root package name */
    private final int f4631h;

    /* renamed from: i, reason: collision with root package name */
    final L f4632i;

    /* renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f4635l;

    /* renamed from: v, reason: collision with root package name */
    private View f4636v;

    /* renamed from: w, reason: collision with root package name */
    View f4637w;

    /* renamed from: x, reason: collision with root package name */
    private j.a f4638x;

    /* renamed from: y, reason: collision with root package name */
    ViewTreeObserver f4639y;

    /* renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f4633j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f4634k = new b();

    /* renamed from: W0, reason: collision with root package name */
    private int f4620W0 = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!l.this.a() || l.this.f4632i.B()) {
                return;
            }
            View view = l.this.f4637w;
            if (view == null || !view.isShown()) {
                l.this.dismiss();
            } else {
                l.this.f4632i.h();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.f4639y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.f4639y = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.f4639y.removeGlobalOnLayoutListener(lVar.f4633j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, e eVar, View view, int i5, int i6, boolean z5) {
        this.f4625b = context;
        this.f4626c = eVar;
        this.f4628e = z5;
        this.f4627d = new d(eVar, LayoutInflater.from(context), z5, f4619Y0);
        this.f4630g = i5;
        this.f4631h = i6;
        Resources resources = context.getResources();
        this.f4629f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC2189d.f21954b));
        this.f4636v = view;
        this.f4632i = new L(context, null, i5, i6);
        eVar.c(this, context);
    }

    private boolean z() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f4621X || (view = this.f4636v) == null) {
            return false;
        }
        this.f4637w = view;
        this.f4632i.K(this);
        this.f4632i.L(this);
        this.f4632i.J(true);
        View view2 = this.f4637w;
        boolean z5 = this.f4639y == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f4639y = viewTreeObserver;
        if (z5) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f4633j);
        }
        view2.addOnAttachStateChangeListener(this.f4634k);
        this.f4632i.D(view2);
        this.f4632i.G(this.f4620W0);
        if (!this.f4623Y) {
            this.f4624Z = h.o(this.f4627d, null, this.f4625b, this.f4629f);
            this.f4623Y = true;
        }
        this.f4632i.F(this.f4624Z);
        this.f4632i.I(2);
        this.f4632i.H(n());
        this.f4632i.h();
        ListView j5 = this.f4632i.j();
        j5.setOnKeyListener(this);
        if (this.f4622X0 && this.f4626c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f4625b).inflate(AbstractC2192g.f22064l, (ViewGroup) j5, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f4626c.x());
            }
            frameLayout.setEnabled(false);
            j5.addHeaderView(frameLayout, null, false);
        }
        this.f4632i.p(this.f4627d);
        this.f4632i.h();
        return true;
    }

    @Override // s.InterfaceC2355e
    public boolean a() {
        return !this.f4621X && this.f4632i.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z5) {
        if (eVar != this.f4626c) {
            return;
        }
        dismiss();
        j.a aVar = this.f4638x;
        if (aVar != null) {
            aVar.b(eVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z5) {
        this.f4623Y = false;
        d dVar = this.f4627d;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // s.InterfaceC2355e
    public void dismiss() {
        if (a()) {
            this.f4632i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.f4638x = aVar;
    }

    @Override // s.InterfaceC2355e
    public void h() {
        if (!z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // s.InterfaceC2355e
    public ListView j() {
        return this.f4632i.j();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean k(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f4625b, mVar, this.f4637w, this.f4628e, this.f4630g, this.f4631h);
            iVar.j(this.f4638x);
            iVar.g(h.x(mVar));
            iVar.i(this.f4635l);
            this.f4635l = null;
            this.f4626c.e(false);
            int b5 = this.f4632i.b();
            int o5 = this.f4632i.o();
            if ((Gravity.getAbsoluteGravity(this.f4620W0, this.f4636v.getLayoutDirection()) & 7) == 5) {
                b5 += this.f4636v.getWidth();
            }
            if (iVar.n(b5, o5)) {
                j.a aVar = this.f4638x;
                if (aVar == null) {
                    return true;
                }
                aVar.c(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void l(e eVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f4621X = true;
        this.f4626c.close();
        ViewTreeObserver viewTreeObserver = this.f4639y;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f4639y = this.f4637w.getViewTreeObserver();
            }
            this.f4639y.removeGlobalOnLayoutListener(this.f4633j);
            this.f4639y = null;
        }
        this.f4637w.removeOnAttachStateChangeListener(this.f4634k);
        PopupWindow.OnDismissListener onDismissListener = this.f4635l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i5, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i5 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(View view) {
        this.f4636v = view;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(boolean z5) {
        this.f4627d.d(z5);
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i5) {
        this.f4620W0 = i5;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i5) {
        this.f4632i.d(i5);
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f4635l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(boolean z5) {
        this.f4622X0 = z5;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(int i5) {
        this.f4632i.l(i5);
    }
}
