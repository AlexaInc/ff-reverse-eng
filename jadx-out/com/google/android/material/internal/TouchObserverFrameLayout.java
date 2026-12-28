package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TouchObserverFrameLayout extends android.widget.FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private android.view.View.OnTouchListener f20649a;

    public TouchObserverFrameLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(android.view.MotionEvent motionEvent) {
        android.view.View.OnTouchListener onTouchListener = this.f20649a;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnTouchListener(android.view.View.OnTouchListener onTouchListener) {
        this.f20649a = onTouchListener;
    }
}
