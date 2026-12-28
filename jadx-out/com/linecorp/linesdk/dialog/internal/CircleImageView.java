package com.linecorp.linesdk.dialog.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class CircleImageView extends androidx.appcompat.widget.AppCompatImageView {
    public CircleImageView(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(android.graphics.drawable.Drawable drawable) {
        if (drawable == null) {
            super.setImageDrawable(null);
            return;
        }
        N.c a9 = N.d.a(getContext().getResources(), ((android.graphics.drawable.BitmapDrawable) drawable).getBitmap());
        a9.e(true);
        a9.f(java.lang.Math.max(r3.getWidth(), r3.getHeight()) / 2.0f);
        super.setImageDrawable(a9);
    }
}
