package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.appcompat.view.b;

/* renamed from: androidx.appcompat.app.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0440a {
    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z5);

    public abstract int j();

    public abstract Context k();

    public boolean l() {
        return false;
    }

    public abstract void m(Configuration configuration);

    void n() {
    }

    public abstract boolean o(int i5, KeyEvent keyEvent);

    public boolean p(KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z5);

    public abstract void s(boolean z5);

    public abstract void t(CharSequence charSequence);

    public abstract androidx.appcompat.view.b u(b.a aVar);

    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0079a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f4332a;

        public C0079a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4332a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f22310t);
            this.f4332a = obtainStyledAttributes.getInt(n.j.f22315u, 0);
            obtainStyledAttributes.recycle();
        }

        public C0079a(int i5, int i6) {
            super(i5, i6);
            this.f4332a = 8388627;
        }

        public C0079a(C0079a c0079a) {
            super((ViewGroup.MarginLayoutParams) c0079a);
            this.f4332a = 0;
            this.f4332a = c0079a.f4332a;
        }

        public C0079a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4332a = 0;
        }
    }
}
