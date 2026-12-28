package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import w.AbstractC2432a;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private final int f5330a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5331b;

    public BrowserActionsFallbackMenuView(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5330a = getResources().getDimensionPixelOffset(AbstractC2432a.f23248b);
        this.f5331b = getResources().getDimensionPixelOffset(AbstractC2432a.f23247a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f5330a * 2), this.f5331b), 1073741824), i6);
    }
}
