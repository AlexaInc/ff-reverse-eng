package androidx.appcompat.view.menu;

import W.AbstractC0387s;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.j;
import n.AbstractC2189d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final Context f4606a;

    /* renamed from: b, reason: collision with root package name */
    private final e f4607b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4608c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4609d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4610e;

    /* renamed from: f, reason: collision with root package name */
    private View f4611f;

    /* renamed from: g, reason: collision with root package name */
    private int f4612g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4613h;

    /* renamed from: i, reason: collision with root package name */
    private j.a f4614i;

    /* renamed from: j, reason: collision with root package name */
    private h f4615j;

    /* renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f4616k;

    /* renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f4617l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z5, int i5) {
        this(context, eVar, view, z5, i5, 0);
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f4606a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.f4606a.getResources().getDimensionPixelSize(AbstractC2189d.f21953a) ? new b(this.f4606a, this.f4611f, this.f4609d, this.f4610e, this.f4608c) : new l(this.f4606a, this.f4607b, this.f4611f, this.f4609d, this.f4610e, this.f4608c);
        bVar.l(this.f4607b);
        bVar.u(this.f4617l);
        bVar.p(this.f4611f);
        bVar.g(this.f4614i);
        bVar.r(this.f4613h);
        bVar.s(this.f4612g);
        return bVar;
    }

    private void l(int i5, int i6, boolean z5, boolean z6) {
        h c5 = c();
        c5.v(z6);
        if (z5) {
            if ((AbstractC0387s.b(this.f4612g, this.f4611f.getLayoutDirection()) & 7) == 5) {
                i5 -= this.f4611f.getWidth();
            }
            c5.t(i5);
            c5.w(i6);
            int i7 = (int) ((this.f4606a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c5.q(new Rect(i5 - i7, i6 - i7, i5 + i7, i6 + i7));
        }
        c5.h();
    }

    public void b() {
        if (d()) {
            this.f4615j.dismiss();
        }
    }

    public h c() {
        if (this.f4615j == null) {
            this.f4615j = a();
        }
        return this.f4615j;
    }

    public boolean d() {
        h hVar = this.f4615j;
        return hVar != null && hVar.a();
    }

    protected void e() {
        this.f4615j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f4616k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f4611f = view;
    }

    public void g(boolean z5) {
        this.f4613h = z5;
        h hVar = this.f4615j;
        if (hVar != null) {
            hVar.r(z5);
        }
    }

    public void h(int i5) {
        this.f4612g = i5;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f4616k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f4614i = aVar;
        h hVar = this.f4615j;
        if (hVar != null) {
            hVar.g(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f4611f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i5, int i6) {
        if (d()) {
            return true;
        }
        if (this.f4611f == null) {
            return false;
        }
        l(i5, i6, true, true);
        return true;
    }

    public i(Context context, e eVar, View view, boolean z5, int i5, int i6) {
        this.f4612g = 8388611;
        this.f4617l = new a();
        this.f4606a = context;
        this.f4607b = eVar;
        this.f4611f = view;
        this.f4608c = z5;
        this.f4609d = i5;
        this.f4610e = i6;
    }
}
