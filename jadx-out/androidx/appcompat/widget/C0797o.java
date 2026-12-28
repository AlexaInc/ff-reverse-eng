package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0797o extends android.widget.PopupWindow {

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f8243b = false;

    /* renamed from: a, reason: collision with root package name */
    private boolean f8244a;

    public C0797o(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        a(context, attributeSet, i9, i10);
    }

    private void a(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(context, attributeSet, n.j.f29217Y1, i9, i10);
        if (v9.s(n.j.f29226a2)) {
            b(v9.a(n.j.f29226a2, false));
        }
        setBackgroundDrawable(v9.g(n.j.f29221Z1));
        v9.x();
    }

    private void b(boolean z9) {
        if (f8243b) {
            this.f8244a = z9;
        } else {
            androidx.core.widget.g.a(this, z9);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(android.view.View view, int i9, int i10) {
        if (f8243b && this.f8244a) {
            i10 -= view.getHeight();
        }
        super.showAsDropDown(view, i9, i10);
    }

    @Override // android.widget.PopupWindow
    public void update(android.view.View view, int i9, int i10, int i11, int i12) {
        if (f8243b && this.f8244a) {
            i10 -= view.getHeight();
        }
        super.update(view, i9, i10, i11, i12);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(android.view.View view, int i9, int i10, int i11) {
        if (f8243b && this.f8244a) {
            i10 -= view.getHeight();
        }
        super.showAsDropDown(view, i9, i10, i11);
    }
}
