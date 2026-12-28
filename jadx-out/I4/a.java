package I4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends androidx.appcompat.widget.C0799q {

    /* renamed from: g, reason: collision with root package name */
    private static final int f1615g = w4.i.f31433n;

    /* renamed from: h, reason: collision with root package name */
    private static final int[][] f1616h = {new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: e, reason: collision with root package name */
    private android.content.res.ColorStateList f1617e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1618f;

    public a(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, w4.AbstractC3365a.f31201L);
    }

    private android.content.res.ColorStateList getMaterialThemeColorsTintList() {
        if (this.f1617e == null) {
            int d9 = C4.a.d(this, w4.AbstractC3365a.f31221f);
            int d10 = C4.a.d(this, w4.AbstractC3365a.f31224i);
            int d11 = C4.a.d(this, w4.AbstractC3365a.f31227l);
            int[][] iArr = f1616h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C4.a.k(d11, d9, 1.0f);
            iArr2[1] = C4.a.k(d11, d10, 0.54f);
            iArr2[2] = C4.a.k(d11, d10, 0.38f);
            iArr2[3] = C4.a.k(d11, d10, 0.38f);
            this.f1617e = new android.content.res.ColorStateList(iArr, iArr2);
        }
        return this.f1617e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1618f && androidx.core.widget.c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z9) {
        this.f1618f = z9;
        if (z9) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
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
            int r4 = I4.a.f1615g
            android.content.Context r7 = P4.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = w4.j.f31857w3
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            int r9 = w4.j.f31866x3
            boolean r9 = r8.hasValue(r9)
            if (r9 == 0) goto L29
            int r9 = w4.j.f31866x3
            android.content.res.ColorStateList r9 = J4.c.a(r0, r8, r9)
            androidx.core.widget.c.d(r6, r9)
        L29:
            int r9 = w4.j.f31875y3
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f1618f = r7
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.a.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
