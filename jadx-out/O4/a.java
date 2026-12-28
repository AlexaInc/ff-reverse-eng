package O4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends androidx.appcompat.widget.AppCompatTextView {
    public a(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    private void f(android.content.res.Resources.Theme theme, int i9) {
        android.content.res.TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i9, w4.j.f31470D3);
        int j9 = j(getContext(), obtainStyledAttributes, w4.j.f31488F3, w4.j.f31497G3);
        obtainStyledAttributes.recycle();
        if (j9 >= 0) {
            setLineHeight(j9);
        }
    }

    private static boolean g(android.content.Context context) {
        return J4.b.b(context, w4.AbstractC3365a.f31211V, true);
    }

    private static int h(android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, int i9, int i10) {
        android.content.res.TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, w4.j.f31506H3, i9, i10);
        int resourceId = obtainStyledAttributes.getResourceId(w4.j.f31515I3, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private void i(android.util.AttributeSet attributeSet, int i9, int i10) {
        int h9;
        android.content.Context context = getContext();
        if (g(context)) {
            android.content.res.Resources.Theme theme = context.getTheme();
            if (k(context, theme, attributeSet, i9, i10) || (h9 = h(theme, attributeSet, i9, i10)) == -1) {
                return;
            }
            f(theme, h9);
        }
    }

    private static int j(android.content.Context context, android.content.res.TypedArray typedArray, int... iArr) {
        int i9 = -1;
        for (int i10 = 0; i10 < iArr.length && i9 < 0; i10++) {
            i9 = J4.c.c(context, typedArray, iArr[i10], -1);
        }
        return i9;
    }

    private static boolean k(android.content.Context context, android.content.res.Resources.Theme theme, android.util.AttributeSet attributeSet, int i9, int i10) {
        android.content.res.TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, w4.j.f31506H3, i9, i10);
        int j9 = j(context, obtainStyledAttributes, w4.j.f31523J3, w4.j.f31531K3);
        obtainStyledAttributes.recycle();
        return j9 != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(android.content.Context context, int i9) {
        super.setTextAppearance(context, i9);
        if (g(context)) {
            f(context.getTheme(), i9);
        }
    }

    public a(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(P4.a.c(context, attributeSet, i9, 0), attributeSet, i9);
        i(attributeSet, i9, 0);
    }
}
