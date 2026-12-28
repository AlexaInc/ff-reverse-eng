package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import n.AbstractC2186a;

/* renamed from: androidx.appcompat.widget.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0463t extends SeekBar {

    /* renamed from: a, reason: collision with root package name */
    private final C0464u f5310a;

    public C0463t(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2186a.f21912G);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f5310a.h();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f5310a.i();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f5310a.g(canvas);
    }

    public C0463t(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        S.a(this, getContext());
        C0464u c0464u = new C0464u(this);
        this.f5310a = c0464u;
        c0464u.c(attributeSet, i5);
    }
}
