package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class r extends android.widget.RatingBar {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.C0798p f8252a;

    public r(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28918E);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        android.graphics.Bitmap b9 = this.f8252a.b();
        if (b9 != null) {
            setMeasuredDimension(android.view.View.resolveSizeAndState(b9.getWidth() * getNumStars(), i9, 0), getMeasuredHeight());
        }
    }

    public r(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        androidx.appcompat.widget.S.a(this, getContext());
        androidx.appcompat.widget.C0798p c0798p = new androidx.appcompat.widget.C0798p(this);
        this.f8252a = c0798p;
        c0798p.c(attributeSet, i9);
    }
}
