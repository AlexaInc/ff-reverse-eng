package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ClippableRoundedCornerLayout extends android.widget.FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private android.graphics.Path f20634a;

    /* renamed from: b, reason: collision with root package name */
    private float f20635b;

    public ClippableRoundedCornerLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        if (this.f20634a == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f20634a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    public float getCornerRadius() {
        return this.f20635b;
    }
}
