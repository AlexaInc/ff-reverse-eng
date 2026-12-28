package I4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.C0461q;
import androidx.core.widget.c;
import w4.AbstractC2443a;
import w4.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends C0461q {

    /* renamed from: g, reason: collision with root package name */
    private static final int f965g = i.f23521n;

    /* renamed from: h, reason: collision with root package name */
    private static final int[][] f966h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: e, reason: collision with root package name */
    private ColorStateList f967e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f968f;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23289L);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f967e == null) {
            int d5 = C4.a.d(this, AbstractC2443a.f23309f);
            int d6 = C4.a.d(this, AbstractC2443a.f23312i);
            int d7 = C4.a.d(this, AbstractC2443a.f23315l);
            int[][] iArr = f966h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C4.a.k(d7, d5, 1.0f);
            iArr2[1] = C4.a.k(d7, d6, 0.54f);
            iArr2[2] = C4.a.k(d7, d6, 0.38f);
            iArr2[3] = C4.a.k(d7, d6, 0.38f);
            this.f967e = new ColorStateList(iArr, iArr2);
        }
        return this.f967e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f968f && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f968f = z5;
        if (z5) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = I4.a.f965g
            android.content.Context r7 = P4.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = w4.j.f23818w3
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            int r9 = w4.j.f23824x3
            boolean r9 = r8.hasValue(r9)
            if (r9 == 0) goto L29
            int r9 = w4.j.f23824x3
            android.content.res.ColorStateList r9 = J4.c.a(r0, r8, r9)
            androidx.core.widget.c.d(r6, r9)
        L29:
            int r9 = w4.j.f23830y3
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f968f = r7
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.a.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
