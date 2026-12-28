package com.google.android.material.snackbar;

import H4.d;
import W.X;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import w4.AbstractC2443a;
import w4.AbstractC2445c;
import w4.e;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private TextView f17755a;

    /* renamed from: b, reason: collision with root package name */
    private Button f17756b;

    /* renamed from: c, reason: collision with root package name */
    private final TimeInterpolator f17757c;

    /* renamed from: d, reason: collision with root package name */
    private int f17758d;

    public SnackbarContentLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17757c = d.g(context, AbstractC2443a.f23284G, AbstractC2500a.f24010b);
    }

    private static void a(View view, int i5, int i6) {
        if (X.V(view)) {
            X.C0(view, X.H(view), i5, X.G(view), i6);
        } else {
            view.setPadding(view.getPaddingLeft(), i5, view.getPaddingRight(), i6);
        }
    }

    private boolean b(int i5, int i6, int i7) {
        boolean z5;
        if (i5 != getOrientation()) {
            setOrientation(i5);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f17755a.getPaddingTop() == i6 && this.f17755a.getPaddingBottom() == i7) {
            return z5;
        }
        a(this.f17755a, i6, i7);
        return true;
    }

    public Button getActionView() {
        return this.f17756b;
    }

    public TextView getMessageView() {
        return this.f17755a;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17755a = (TextView) findViewById(e.f23410J);
        this.f17756b = (Button) findViewById(e.f23409I);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC2445c.f23369e);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(AbstractC2445c.f23368d);
        Layout layout = this.f17755a.getLayout();
        boolean z5 = layout != null && layout.getLineCount() > 1;
        if (!z5 || this.f17758d <= 0 || this.f17756b.getMeasuredWidth() <= this.f17758d) {
            if (!z5) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i5, i6);
    }

    public void setMaxInlineActionWidth(int i5) {
        this.f17758d = i5;
    }
}
