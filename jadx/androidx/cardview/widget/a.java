package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class a implements c {
    a() {
    }

    private d o(b bVar) {
        return (d) bVar.d();
    }

    @Override // androidx.cardview.widget.c
    public void a(b bVar, Context context, ColorStateList colorStateList, float f5, float f6, float f7) {
        bVar.a(new d(colorStateList, f5));
        View e5 = bVar.e();
        e5.setClipToOutline(true);
        e5.setElevation(f6);
        n(bVar, f7);
    }

    @Override // androidx.cardview.widget.c
    public void b(b bVar, float f5) {
        o(bVar).h(f5);
    }

    @Override // androidx.cardview.widget.c
    public float c(b bVar) {
        return bVar.e().getElevation();
    }

    @Override // androidx.cardview.widget.c
    public float d(b bVar) {
        return o(bVar).d();
    }

    @Override // androidx.cardview.widget.c
    public void e(b bVar) {
        n(bVar, g(bVar));
    }

    @Override // androidx.cardview.widget.c
    public void f(b bVar, float f5) {
        bVar.e().setElevation(f5);
    }

    @Override // androidx.cardview.widget.c
    public float g(b bVar) {
        return o(bVar).c();
    }

    @Override // androidx.cardview.widget.c
    public ColorStateList h(b bVar) {
        return o(bVar).b();
    }

    @Override // androidx.cardview.widget.c
    public void i() {
    }

    @Override // androidx.cardview.widget.c
    public float j(b bVar) {
        return d(bVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.c
    public float k(b bVar) {
        return d(bVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.c
    public void l(b bVar) {
        n(bVar, g(bVar));
    }

    @Override // androidx.cardview.widget.c
    public void m(b bVar, ColorStateList colorStateList) {
        o(bVar).f(colorStateList);
    }

    @Override // androidx.cardview.widget.c
    public void n(b bVar, float f5) {
        o(bVar).g(f5, bVar.c(), bVar.b());
        p(bVar);
    }

    public void p(b bVar) {
        if (!bVar.c()) {
            bVar.f(0, 0, 0, 0);
            return;
        }
        float g5 = g(bVar);
        float d5 = d(bVar);
        int ceil = (int) Math.ceil(e.a(g5, d5, bVar.b()));
        int ceil2 = (int) Math.ceil(e.b(g5, d5, bVar.b()));
        bVar.f(ceil, ceil2, ceil, ceil2);
    }
}
