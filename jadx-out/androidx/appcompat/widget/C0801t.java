package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0801t extends android.widget.SeekBar {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.C0802u f8253a;

    public C0801t(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28920G);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f8253a.h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f8253a.i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(android.graphics.Canvas canvas) {
        super.onDraw(canvas);
        this.f8253a.g(canvas);
    }

    public C0801t(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        androidx.appcompat.widget.S.a(this, getContext());
        androidx.appcompat.widget.C0802u c0802u = new androidx.appcompat.widget.C0802u(this);
        this.f8253a = c0802u;
        c0802u.c(attributeSet, i9);
    }
}
