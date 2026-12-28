package O4;

import J4.b;
import J4.c;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import w4.AbstractC2443a;
import w4.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends AppCompatTextView {
    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private void f(Resources.Theme theme, int i5) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(i5, j.f23549D3);
        int j5 = j(getContext(), obtainStyledAttributes, j.f23561F3, j.f23567G3);
        obtainStyledAttributes.recycle();
        if (j5 >= 0) {
            setLineHeight(j5);
        }
    }

    private static boolean g(Context context) {
        return b.b(context, AbstractC2443a.f23299V, true);
    }

    private static int h(Resources.Theme theme, AttributeSet attributeSet, int i5, int i6) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, j.f23573H3, i5, i6);
        int resourceId = obtainStyledAttributes.getResourceId(j.f23579I3, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    private void i(AttributeSet attributeSet, int i5, int i6) {
        int h5;
        Context context = getContext();
        if (g(context)) {
            Resources.Theme theme = context.getTheme();
            if (k(context, theme, attributeSet, i5, i6) || (h5 = h(theme, attributeSet, i5, i6)) == -1) {
                return;
            }
            f(theme, h5);
        }
    }

    private static int j(Context context, TypedArray typedArray, int... iArr) {
        int i5 = -1;
        for (int i6 = 0; i6 < iArr.length && i5 < 0; i6++) {
            i5 = c.c(context, typedArray, iArr[i6], -1);
        }
        return i5;
    }

    private static boolean k(Context context, Resources.Theme theme, AttributeSet attributeSet, int i5, int i6) {
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, j.f23573H3, i5, i6);
        int j5 = j(context, obtainStyledAttributes, j.f23585J3, j.f23591K3);
        obtainStyledAttributes.recycle();
        return j5 != -1;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        if (g(context)) {
            f(context.getTheme(), i5);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i5) {
        super(P4.a.c(context, attributeSet, i5, 0), attributeSet, i5);
        i(attributeSet, i5, 0);
    }
}
