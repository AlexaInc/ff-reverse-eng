package androidx.appcompat.app;

/* renamed from: androidx.appcompat.app.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0778a {
    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z9);

    public abstract int j();

    public abstract android.content.Context k();

    public boolean l() {
        return false;
    }

    public abstract void m(android.content.res.Configuration configuration);

    void n() {
    }

    public abstract boolean o(int i9, android.view.KeyEvent keyEvent);

    public boolean p(android.view.KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z9);

    public abstract void s(boolean z9);

    public abstract void t(java.lang.CharSequence charSequence);

    public abstract androidx.appcompat.view.b u(androidx.appcompat.view.b.a aVar);

    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    public static class C0143a extends android.view.ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f7275a;

        public C0143a(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7275a = 0;
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.j.f29318t);
            this.f7275a = obtainStyledAttributes.getInt(n.j.f29323u, 0);
            obtainStyledAttributes.recycle();
        }

        public C0143a(int i9, int i10) {
            super(i9, i10);
            this.f7275a = 8388627;
        }

        public C0143a(androidx.appcompat.app.AbstractC0778a.C0143a c0143a) {
            super((android.view.ViewGroup.MarginLayoutParams) c0143a);
            this.f7275a = 0;
            this.f7275a = c0143a.f7275a;
        }

        public C0143a(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7275a = 0;
        }
    }
}
