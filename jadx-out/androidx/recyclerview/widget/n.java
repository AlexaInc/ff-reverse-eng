package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class n extends androidx.recyclerview.widget.RecyclerView.l {

    /* renamed from: g, reason: collision with root package name */
    boolean f11132g = true;

    public final void A(androidx.recyclerview.widget.RecyclerView.B b9) {
        I(b9);
        h(b9);
    }

    public final void B(androidx.recyclerview.widget.RecyclerView.B b9) {
        J(b9);
    }

    public final void C(androidx.recyclerview.widget.RecyclerView.B b9, boolean z9) {
        K(b9, z9);
        h(b9);
    }

    public final void D(androidx.recyclerview.widget.RecyclerView.B b9, boolean z9) {
        L(b9, z9);
    }

    public final void E(androidx.recyclerview.widget.RecyclerView.B b9) {
        M(b9);
        h(b9);
    }

    public final void F(androidx.recyclerview.widget.RecyclerView.B b9) {
        N(b9);
    }

    public final void G(androidx.recyclerview.widget.RecyclerView.B b9) {
        O(b9);
        h(b9);
    }

    public final void H(androidx.recyclerview.widget.RecyclerView.B b9) {
        P(b9);
    }

    public void I(androidx.recyclerview.widget.RecyclerView.B b9) {
    }

    public void J(androidx.recyclerview.widget.RecyclerView.B b9) {
    }

    public void K(androidx.recyclerview.widget.RecyclerView.B b9, boolean z9) {
    }

    public void L(androidx.recyclerview.widget.RecyclerView.B b9, boolean z9) {
    }

    public void M(androidx.recyclerview.widget.RecyclerView.B b9) {
    }

    public void N(androidx.recyclerview.widget.RecyclerView.B b9) {
    }

    public void O(androidx.recyclerview.widget.RecyclerView.B b9) {
    }

    public void P(androidx.recyclerview.widget.RecyclerView.B b9) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean a(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
        int i9;
        int i10;
        return (bVar == null || ((i9 = bVar.f10849a) == (i10 = bVar2.f10849a) && bVar.f10850b == bVar2.f10850b)) ? w(b9) : y(b9, i9, bVar.f10850b, i10, bVar2.f10850b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean b(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.B b10, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
        int i9;
        int i10;
        int i11 = bVar.f10849a;
        int i12 = bVar.f10850b;
        if (b10.J()) {
            int i13 = bVar.f10849a;
            i10 = bVar.f10850b;
            i9 = i13;
        } else {
            i9 = bVar2.f10849a;
            i10 = bVar2.f10850b;
        }
        return x(b9, b10, i11, i12, i9, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean c(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
        int i9 = bVar.f10849a;
        int i10 = bVar.f10850b;
        android.view.View view = b9.f10817a;
        int left = bVar2 == null ? view.getLeft() : bVar2.f10849a;
        int top = bVar2 == null ? view.getTop() : bVar2.f10850b;
        if (b9.v() || (i9 == left && i10 == top)) {
            return z(b9);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return y(b9, i9, i10, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean d(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.l.b bVar, androidx.recyclerview.widget.RecyclerView.l.b bVar2) {
        int i9 = bVar.f10849a;
        int i10 = bVar2.f10849a;
        if (i9 != i10 || bVar.f10850b != bVar2.f10850b) {
            return y(b9, i9, bVar.f10850b, i10, bVar2.f10850b);
        }
        E(b9);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean f(androidx.recyclerview.widget.RecyclerView.B b9) {
        return !this.f11132g || b9.t();
    }

    public abstract boolean w(androidx.recyclerview.widget.RecyclerView.B b9);

    public abstract boolean x(androidx.recyclerview.widget.RecyclerView.B b9, androidx.recyclerview.widget.RecyclerView.B b10, int i9, int i10, int i11, int i12);

    public abstract boolean y(androidx.recyclerview.widget.RecyclerView.B b9, int i9, int i10, int i11, int i12);

    public abstract boolean z(androidx.recyclerview.widget.RecyclerView.B b9);
}
