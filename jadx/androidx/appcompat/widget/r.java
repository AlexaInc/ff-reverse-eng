package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import n.AbstractC2186a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class r extends RatingBar {

    /* renamed from: a, reason: collision with root package name */
    private final C0460p f5309a;

    public r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2186a.f21910E);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        Bitmap b5 = this.f5309a.b();
        if (b5 != null) {
            setMeasuredDimension(View.resolveSizeAndState(b5.getWidth() * getNumStars(), i5, 0), getMeasuredHeight());
        }
    }

    public r(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        S.a(this, getContext());
        C0460p c0460p = new C0460p(this);
        this.f5309a = c0460p;
        c0460p.c(attributeSet, i5);
    }
}
