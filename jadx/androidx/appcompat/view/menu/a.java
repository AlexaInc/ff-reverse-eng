package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements j {

    /* renamed from: a, reason: collision with root package name */
    protected Context f4478a;

    /* renamed from: b, reason: collision with root package name */
    protected Context f4479b;

    /* renamed from: c, reason: collision with root package name */
    protected e f4480c;

    /* renamed from: d, reason: collision with root package name */
    protected LayoutInflater f4481d;

    /* renamed from: e, reason: collision with root package name */
    protected LayoutInflater f4482e;

    /* renamed from: f, reason: collision with root package name */
    private j.a f4483f;

    /* renamed from: g, reason: collision with root package name */
    private int f4484g;

    /* renamed from: h, reason: collision with root package name */
    private int f4485h;

    /* renamed from: i, reason: collision with root package name */
    protected k f4486i;

    /* renamed from: j, reason: collision with root package name */
    private int f4487j;

    public a(Context context, int i5, int i6) {
        this.f4478a = context;
        this.f4481d = LayoutInflater.from(context);
        this.f4484g = i5;
        this.f4485h = i6;
    }

    protected void a(View view, int i5) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f4486i).addView(view, i5);
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z5) {
        j.a aVar = this.f4483f;
        if (aVar != null) {
            aVar.b(eVar, z5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z5) {
        ViewGroup viewGroup = (ViewGroup) this.f4486i;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f4480c;
        int i5 = 0;
        if (eVar != null) {
            eVar.r();
            ArrayList E5 = this.f4480c.E();
            int size = E5.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                g gVar = (g) E5.get(i7);
                if (q(i6, gVar)) {
                    View childAt = viewGroup.getChildAt(i6);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View n5 = n(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        n5.setPressed(false);
                        n5.jumpDrawablesToCurrentState();
                    }
                    if (n5 != childAt) {
                        a(n5, i6);
                    }
                    i6++;
                }
            }
            i5 = i6;
        }
        while (i5 < viewGroup.getChildCount()) {
            if (!l(viewGroup, i5)) {
                i5++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.f4483f = aVar;
    }

    public abstract void h(g gVar, k.a aVar);

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        this.f4479b = context;
        this.f4482e = LayoutInflater.from(context);
        this.f4480c = eVar;
    }

    public k.a j(ViewGroup viewGroup) {
        return (k.a) this.f4481d.inflate(this.f4485h, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.j
    public boolean k(m mVar) {
        j.a aVar = this.f4483f;
        m mVar2 = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            mVar2 = this.f4480c;
        }
        return aVar.c(mVar2);
    }

    protected boolean l(ViewGroup viewGroup, int i5) {
        viewGroup.removeViewAt(i5);
        return true;
    }

    public j.a m() {
        return this.f4483f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View n(g gVar, View view, ViewGroup viewGroup) {
        k.a j5 = view instanceof k.a ? (k.a) view : j(viewGroup);
        h(gVar, j5);
        return (View) j5;
    }

    public k o(ViewGroup viewGroup) {
        if (this.f4486i == null) {
            k kVar = (k) this.f4481d.inflate(this.f4484g, viewGroup, false);
            this.f4486i = kVar;
            kVar.b(this.f4480c);
            c(true);
        }
        return this.f4486i;
    }

    public void p(int i5) {
        this.f4487j = i5;
    }

    public abstract boolean q(int i5, g gVar);
}
