package androidx.browser.browseractions;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class BrowserActionsFallbackMenuView extends android.widget.LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private final int f8273a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8274b;

    public BrowserActionsFallbackMenuView(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8273a = getResources().getDimensionPixelOffset(w.AbstractC3354a.f31160b);
        this.f8274b = getResources().getDimensionPixelOffset(w.AbstractC3354a.f31159a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i9, int i10) {
        super.onMeasure(android.view.View.MeasureSpec.makeMeasureSpec(java.lang.Math.min(getResources().getDisplayMetrics().widthPixels - (this.f8273a * 2), this.f8274b), 1073741824), i10);
    }
}
