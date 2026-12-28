package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e extends b implements e.a {

    /* renamed from: c, reason: collision with root package name */
    private Context f4382c;

    /* renamed from: d, reason: collision with root package name */
    private ActionBarContextView f4383d;

    /* renamed from: e, reason: collision with root package name */
    private b.a f4384e;

    /* renamed from: f, reason: collision with root package name */
    private WeakReference f4385f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4386g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4387h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f4388i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z5) {
        this.f4382c = context;
        this.f4383d = actionBarContextView;
        this.f4384e = aVar;
        androidx.appcompat.view.menu.e T5 = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).T(1);
        this.f4388i = T5;
        T5.S(this);
        this.f4387h = z5;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f4384e.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f4383d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f4386g) {
            return;
        }
        this.f4386g = true;
        this.f4384e.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f4385f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f4388i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f4383d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f4383d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f4383d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f4384e.c(this, this.f4388i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f4383d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f4383d.setCustomView(view);
        this.f4385f = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i5) {
        o(this.f4382c.getString(i5));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f4383d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i5) {
        r(this.f4382c.getString(i5));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f4383d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z5) {
        super.s(z5);
        this.f4383d.setTitleOptional(z5);
    }
}
