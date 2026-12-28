package P4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f3338a = {android.R.attr.theme, w4.AbstractC3365a.f31214Y};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f3339b = {w4.AbstractC3365a.f31240y};

    private static int a(android.content.Context context, android.util.AttributeSet attributeSet) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3338a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    private static int b(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3339b, i9, i10);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static android.content.Context c(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        int b9 = b(context, attributeSet, i9, i10);
        boolean z9 = (context instanceof androidx.appcompat.view.d) && ((androidx.appcompat.view.d) context).c() == b9;
        if (b9 == 0 || z9) {
            return context;
        }
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, b9);
        int a9 = a(context, attributeSet);
        if (a9 != 0) {
            dVar.getTheme().applyStyle(a9, true);
        }
        return dVar;
    }
}
