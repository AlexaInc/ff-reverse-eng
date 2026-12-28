package androidx.appcompat.view.menu;

import W.AbstractC0387s;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.K;
import androidx.appcompat.widget.L;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n.AbstractC2189d;
import n.AbstractC2192g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b extends h implements View.OnKeyListener, PopupWindow.OnDismissListener, j {

    /* renamed from: e1, reason: collision with root package name */
    private static final int f4488e1 = AbstractC2192g.f22057e;

    /* renamed from: W0, reason: collision with root package name */
    private int f4489W0;

    /* renamed from: X0, reason: collision with root package name */
    private int f4491X0;

    /* renamed from: Y, reason: collision with root package name */
    private boolean f4492Y;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f4494Z;

    /* renamed from: Z0, reason: collision with root package name */
    private boolean f4495Z0;

    /* renamed from: a1, reason: collision with root package name */
    private j.a f4496a1;

    /* renamed from: b, reason: collision with root package name */
    private final Context f4497b;

    /* renamed from: b1, reason: collision with root package name */
    ViewTreeObserver f4498b1;

    /* renamed from: c, reason: collision with root package name */
    private final int f4499c;

    /* renamed from: c1, reason: collision with root package name */
    private PopupWindow.OnDismissListener f4500c1;

    /* renamed from: d, reason: collision with root package name */
    private final int f4501d;

    /* renamed from: d1, reason: collision with root package name */
    boolean f4502d1;

    /* renamed from: e, reason: collision with root package name */
    private final int f4503e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f4504f;

    /* renamed from: g, reason: collision with root package name */
    final Handler f4505g;

    /* renamed from: x, reason: collision with root package name */
    private View f4513x;

    /* renamed from: y, reason: collision with root package name */
    View f4514y;

    /* renamed from: h, reason: collision with root package name */
    private final List f4506h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    final List f4507i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f4508j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f4509k = new ViewOnAttachStateChangeListenerC0080b();

    /* renamed from: l, reason: collision with root package name */
    private final K f4510l = new c();

    /* renamed from: v, reason: collision with root package name */
    private int f4511v = 0;

    /* renamed from: w, reason: collision with root package name */
    private int f4512w = 0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f4493Y0 = false;

    /* renamed from: X, reason: collision with root package name */
    private int f4490X = D();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.a() || b.this.f4507i.size() <= 0 || ((d) b.this.f4507i.get(0)).f4522a.B()) {
                return;
            }
            View view = b.this.f4514y;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator it = b.this.f4507i.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f4522a.h();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC0080b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0080b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.f4498b1;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.f4498b1 = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.f4498b1.removeGlobalOnLayoutListener(bVar.f4508j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements K {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f4518a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f4519b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f4520c;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f4518a = dVar;
                this.f4519b = menuItem;
                this.f4520c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f4518a;
                if (dVar != null) {
                    b.this.f4502d1 = true;
                    dVar.f4523b.e(false);
                    b.this.f4502d1 = false;
                }
                if (this.f4519b.isEnabled() && this.f4519b.hasSubMenu()) {
                    this.f4520c.M(this.f4519b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.K
        public void c(e eVar, MenuItem menuItem) {
            b.this.f4505g.removeCallbacksAndMessages(null);
            int size = b.this.f4507i.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    i5 = -1;
                    break;
                } else if (eVar == ((d) b.this.f4507i.get(i5)).f4523b) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 == -1) {
                return;
            }
            int i6 = i5 + 1;
            b.this.f4505g.postAtTime(new a(i6 < b.this.f4507i.size() ? (d) b.this.f4507i.get(i6) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.K
        public void f(e eVar, MenuItem menuItem) {
            b.this.f4505g.removeCallbacksAndMessages(eVar);
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        public final L f4522a;

        /* renamed from: b, reason: collision with root package name */
        public final e f4523b;

        /* renamed from: c, reason: collision with root package name */
        public final int f4524c;

        public d(L l5, e eVar, int i5) {
            this.f4522a = l5;
            this.f4523b = eVar;
            this.f4524c = i5;
        }

        public ListView a() {
            return this.f4522a.j();
        }
    }

    public b(Context context, View view, int i5, int i6, boolean z5) {
        this.f4497b = context;
        this.f4513x = view;
        this.f4501d = i5;
        this.f4503e = i6;
        this.f4504f = z5;
        Resources resources = context.getResources();
        this.f4499c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC2189d.f21954b));
        this.f4505g = new Handler();
    }

    private int A(e eVar) {
        int size = this.f4507i.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (eVar == ((d) this.f4507i.get(i5)).f4523b) {
                return i5;
            }
        }
        return -1;
    }

    private MenuItem B(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = eVar.getItem(i5);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int i5;
        int firstVisiblePosition;
        MenuItem B5 = B(dVar.f4523b, eVar);
        if (B5 == null) {
            return null;
        }
        ListView a5 = dVar.a();
        ListAdapter adapter = a5.getAdapter();
        int i6 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i5 = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            i5 = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i6 >= count) {
                i6 = -1;
                break;
            }
            if (B5 == dVar2.getItem(i6)) {
                break;
            }
            i6++;
        }
        if (i6 != -1 && (firstVisiblePosition = (i6 + i5) - a5.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a5.getChildCount()) {
            return a5.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return this.f4513x.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int E(int i5) {
        List list = this.f4507i;
        ListView a5 = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        a5.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f4514y.getWindowVisibleDisplayFrame(rect);
        return this.f4490X == 1 ? (iArr[0] + a5.getWidth()) + i5 > rect.right ? 0 : 1 : iArr[0] - i5 < 0 ? 1 : 0;
    }

    private void F(e eVar) {
        d dVar;
        View view;
        int i5;
        int i6;
        int i7;
        LayoutInflater from = LayoutInflater.from(this.f4497b);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, from, this.f4504f, f4488e1);
        if (!a() && this.f4493Y0) {
            dVar2.d(true);
        } else if (a()) {
            dVar2.d(h.x(eVar));
        }
        int o5 = h.o(dVar2, null, this.f4497b, this.f4499c);
        L z5 = z();
        z5.p(dVar2);
        z5.F(o5);
        z5.G(this.f4512w);
        if (this.f4507i.size() > 0) {
            List list = this.f4507i;
            dVar = (d) list.get(list.size() - 1);
            view = C(dVar, eVar);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            z5.V(false);
            z5.S(null);
            int E5 = E(o5);
            boolean z6 = E5 == 1;
            this.f4490X = E5;
            if (Build.VERSION.SDK_INT >= 26) {
                z5.D(view);
                i6 = 0;
                i5 = 0;
            } else {
                int[] iArr = new int[2];
                this.f4513x.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f4512w & 7) == 5) {
                    iArr[0] = iArr[0] + this.f4513x.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i5 = iArr2[0] - iArr[0];
                i6 = iArr2[1] - iArr[1];
            }
            if ((this.f4512w & 5) == 5) {
                if (!z6) {
                    o5 = view.getWidth();
                    i7 = i5 - o5;
                }
                i7 = i5 + o5;
            } else {
                if (z6) {
                    o5 = view.getWidth();
                    i7 = i5 + o5;
                }
                i7 = i5 - o5;
            }
            z5.d(i7);
            z5.N(true);
            z5.l(i6);
        } else {
            if (this.f4492Y) {
                z5.d(this.f4489W0);
            }
            if (this.f4494Z) {
                z5.l(this.f4491X0);
            }
            z5.H(n());
        }
        this.f4507i.add(new d(z5, eVar, this.f4490X));
        z5.h();
        ListView j5 = z5.j();
        j5.setOnKeyListener(this);
        if (dVar == null && this.f4495Z0 && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(AbstractC2192g.f22064l, (ViewGroup) j5, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            j5.addHeaderView(frameLayout, null, false);
            z5.h();
        }
    }

    private L z() {
        L l5 = new L(this.f4497b, null, this.f4501d, this.f4503e);
        l5.U(this.f4510l);
        l5.L(this);
        l5.K(this);
        l5.D(this.f4513x);
        l5.G(this.f4512w);
        l5.J(true);
        l5.I(2);
        return l5;
    }

    @Override // s.InterfaceC2355e
    public boolean a() {
        return this.f4507i.size() > 0 && ((d) this.f4507i.get(0)).f4522a.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z5) {
        int A5 = A(eVar);
        if (A5 < 0) {
            return;
        }
        int i5 = A5 + 1;
        if (i5 < this.f4507i.size()) {
            ((d) this.f4507i.get(i5)).f4523b.e(false);
        }
        d dVar = (d) this.f4507i.remove(A5);
        dVar.f4523b.P(this);
        if (this.f4502d1) {
            dVar.f4522a.T(null);
            dVar.f4522a.E(0);
        }
        dVar.f4522a.dismiss();
        int size = this.f4507i.size();
        if (size > 0) {
            this.f4490X = ((d) this.f4507i.get(size - 1)).f4524c;
        } else {
            this.f4490X = D();
        }
        if (size != 0) {
            if (z5) {
                ((d) this.f4507i.get(0)).f4523b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f4496a1;
        if (aVar != null) {
            aVar.b(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f4498b1;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f4498b1.removeGlobalOnLayoutListener(this.f4508j);
            }
            this.f4498b1 = null;
        }
        this.f4514y.removeOnAttachStateChangeListener(this.f4509k);
        this.f4500c1.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z5) {
        Iterator it = this.f4507i.iterator();
        while (it.hasNext()) {
            h.y(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // s.InterfaceC2355e
    public void dismiss() {
        int size = this.f4507i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f4507i.toArray(new d[size]);
            for (int i5 = size - 1; i5 >= 0; i5--) {
                d dVar = dVarArr[i5];
                if (dVar.f4522a.a()) {
                    dVar.f4522a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.f4496a1 = aVar;
    }

    @Override // s.InterfaceC2355e
    public void h() {
        if (a()) {
            return;
        }
        Iterator it = this.f4506h.iterator();
        while (it.hasNext()) {
            F((e) it.next());
        }
        this.f4506h.clear();
        View view = this.f4513x;
        this.f4514y = view;
        if (view != null) {
            boolean z5 = this.f4498b1 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f4498b1 = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f4508j);
            }
            this.f4514y.addOnAttachStateChangeListener(this.f4509k);
        }
    }

    @Override // s.InterfaceC2355e
    public ListView j() {
        if (this.f4507i.isEmpty()) {
            return null;
        }
        return ((d) this.f4507i.get(r0.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean k(m mVar) {
        for (d dVar : this.f4507i) {
            if (mVar == dVar.f4523b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        l(mVar);
        j.a aVar = this.f4496a1;
        if (aVar != null) {
            aVar.c(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void l(e eVar) {
        eVar.c(this, this.f4497b);
        if (a()) {
            F(eVar);
        } else {
            this.f4506h.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f4507i.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.f4507i.get(i5);
            if (!dVar.f4522a.a()) {
                break;
            } else {
                i5++;
            }
        }
        if (dVar != null) {
            dVar.f4523b.e(false);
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
        if (this.f4513x != view) {
            this.f4513x = view;
            this.f4512w = AbstractC0387s.b(this.f4511v, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(boolean z5) {
        this.f4493Y0 = z5;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i5) {
        if (this.f4511v != i5) {
            this.f4511v = i5;
            this.f4512w = AbstractC0387s.b(i5, this.f4513x.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i5) {
        this.f4492Y = true;
        this.f4489W0 = i5;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f4500c1 = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(boolean z5) {
        this.f4495Z0 = z5;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(int i5) {
        this.f4494Z = true;
        this.f4491X0 = i5;
    }
}
