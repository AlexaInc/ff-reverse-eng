package androidx.cardview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class a implements androidx.cardview.widget.c {
    a() {
    }

    private androidx.cardview.widget.d o(androidx.cardview.widget.b bVar) {
        return (androidx.cardview.widget.d) bVar.d();
    }

    @Override // androidx.cardview.widget.c
    public void a(androidx.cardview.widget.b bVar, android.content.Context context, android.content.res.ColorStateList colorStateList, float f9, float f10, float f11) {
        bVar.a(new androidx.cardview.widget.d(colorStateList, f9));
        android.view.View e9 = bVar.e();
        e9.setClipToOutline(true);
        e9.setElevation(f10);
        n(bVar, f11);
    }

    @Override // androidx.cardview.widget.c
    public void b(androidx.cardview.widget.b bVar, float f9) {
        o(bVar).h(f9);
    }

    @Override // androidx.cardview.widget.c
    public float c(androidx.cardview.widget.b bVar) {
        return bVar.e().getElevation();
    }

    @Override // androidx.cardview.widget.c
    public float d(androidx.cardview.widget.b bVar) {
        return o(bVar).d();
    }

    @Override // androidx.cardview.widget.c
    public void e(androidx.cardview.widget.b bVar) {
        n(bVar, g(bVar));
    }

    @Override // androidx.cardview.widget.c
    public void f(androidx.cardview.widget.b bVar, float f9) {
        bVar.e().setElevation(f9);
    }

    @Override // androidx.cardview.widget.c
    public float g(androidx.cardview.widget.b bVar) {
        return o(bVar).c();
    }

    @Override // androidx.cardview.widget.c
    public android.content.res.ColorStateList h(androidx.cardview.widget.b bVar) {
        return o(bVar).b();
    }

    @Override // androidx.cardview.widget.c
    public void i() {
    }

    @Override // androidx.cardview.widget.c
    public float j(androidx.cardview.widget.b bVar) {
        return d(bVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.c
    public float k(androidx.cardview.widget.b bVar) {
        return d(bVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.c
    public void l(androidx.cardview.widget.b bVar) {
        n(bVar, g(bVar));
    }

    @Override // androidx.cardview.widget.c
    public void m(androidx.cardview.widget.b bVar, android.content.res.ColorStateList colorStateList) {
        o(bVar).f(colorStateList);
    }

    @Override // androidx.cardview.widget.c
    public void n(androidx.cardview.widget.b bVar, float f9) {
        o(bVar).g(f9, bVar.c(), bVar.b());
        p(bVar);
    }

    public void p(androidx.cardview.widget.b bVar) {
        if (!bVar.c()) {
            bVar.f(0, 0, 0, 0);
            return;
        }
        float g9 = g(bVar);
        float d9 = d(bVar);
        int ceil = (int) java.lang.Math.ceil(androidx.cardview.widget.e.a(g9, d9, bVar.b()));
        int ceil2 = (int) java.lang.Math.ceil(androidx.cardview.widget.e.b(g9, d9, bVar.b()));
        bVar.f(ceil, ceil2, ceil, ceil2);
    }
}
