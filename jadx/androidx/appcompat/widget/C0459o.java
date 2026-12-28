package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* renamed from: androidx.appcompat.widget.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0459o extends PopupWindow {

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f5300b = false;

    /* renamed from: a, reason: collision with root package name */
    private boolean f5301a;

    public C0459o(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        a(context, attributeSet, i5, i6);
    }

    private void a(Context context, AttributeSet attributeSet, int i5, int i6) {
        W v5 = W.v(context, attributeSet, n.j.f22209Y1, i5, i6);
        if (v5.s(n.j.f22218a2)) {
            b(v5.a(n.j.f22218a2, false));
        }
        setBackgroundDrawable(v5.g(n.j.f22213Z1));
        v5.x();
    }

    private void b(boolean z5) {
        if (f5300b) {
            this.f5301a = z5;
        } else {
            androidx.core.widget.g.a(this, z5);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i5, int i6) {
        if (f5300b && this.f5301a) {
            i6 -= view.getHeight();
        }
        super.showAsDropDown(view, i5, i6);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i5, int i6, int i7, int i8) {
        if (f5300b && this.f5301a) {
            i6 -= view.getHeight();
        }
        super.update(view, i5, i6, i7, i8);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i5, int i6, int i7) {
        if (f5300b && this.f5301a) {
            i6 -= view.getHeight();
        }
        super.showAsDropDown(view, i5, i6, i7);
    }
}
