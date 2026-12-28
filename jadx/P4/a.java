package P4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.view.d;
import w4.AbstractC2443a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f1950a = {R.attr.theme, AbstractC2443a.f23302Y};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f1951b = {AbstractC2443a.f23328y};

    private static int a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1950a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    private static int b(Context context, AttributeSet attributeSet, int i5, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1951b, i5, i6);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static Context c(Context context, AttributeSet attributeSet, int i5, int i6) {
        int b5 = b(context, attributeSet, i5, i6);
        boolean z5 = (context instanceof d) && ((d) context).c() == b5;
        if (b5 == 0 || z5) {
            return context;
        }
        d dVar = new d(context, b5);
        int a5 = a(context, attributeSet);
        if (a5 != 0) {
            dVar.getTheme().applyStyle(a5, true);
        }
        return dVar;
    }
}
