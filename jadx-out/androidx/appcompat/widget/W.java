package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class W {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f8123a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.res.TypedArray f8124b;

    /* renamed from: c, reason: collision with root package name */
    private android.util.TypedValue f8125c;

    private W(android.content.Context context, android.content.res.TypedArray typedArray) {
        this.f8123a = context;
        this.f8124b = typedArray;
    }

    public static androidx.appcompat.widget.W t(android.content.Context context, int i9, int[] iArr) {
        return new androidx.appcompat.widget.W(context, context.obtainStyledAttributes(i9, iArr));
    }

    public static androidx.appcompat.widget.W u(android.content.Context context, android.util.AttributeSet attributeSet, int[] iArr) {
        return new androidx.appcompat.widget.W(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static androidx.appcompat.widget.W v(android.content.Context context, android.util.AttributeSet attributeSet, int[] iArr, int i9, int i10) {
        return new androidx.appcompat.widget.W(context, context.obtainStyledAttributes(attributeSet, iArr, i9, i10));
    }

    public boolean a(int i9, boolean z9) {
        return this.f8124b.getBoolean(i9, z9);
    }

    public int b(int i9, int i10) {
        return this.f8124b.getColor(i9, i10);
    }

    public android.content.res.ColorStateList c(int i9) {
        int resourceId;
        android.content.res.ColorStateList a9;
        return (!this.f8124b.hasValue(i9) || (resourceId = this.f8124b.getResourceId(i9, 0)) == 0 || (a9 = o.AbstractC3024a.a(this.f8123a, resourceId)) == null) ? this.f8124b.getColorStateList(i9) : a9;
    }

    public float d(int i9, float f9) {
        return this.f8124b.getDimension(i9, f9);
    }

    public int e(int i9, int i10) {
        return this.f8124b.getDimensionPixelOffset(i9, i10);
    }

    public int f(int i9, int i10) {
        return this.f8124b.getDimensionPixelSize(i9, i10);
    }

    public android.graphics.drawable.Drawable g(int i9) {
        int resourceId;
        return (!this.f8124b.hasValue(i9) || (resourceId = this.f8124b.getResourceId(i9, 0)) == 0) ? this.f8124b.getDrawable(i9) : o.AbstractC3024a.b(this.f8123a, resourceId);
    }

    public android.graphics.drawable.Drawable h(int i9) {
        int resourceId;
        if (!this.f8124b.hasValue(i9) || (resourceId = this.f8124b.getResourceId(i9, 0)) == 0) {
            return null;
        }
        return androidx.appcompat.widget.C0790h.b().d(this.f8123a, resourceId, true);
    }

    public float i(int i9, float f9) {
        return this.f8124b.getFloat(i9, f9);
    }

    public android.graphics.Typeface j(int i9, int i10, L.h.e eVar) {
        int resourceId = this.f8124b.getResourceId(i9, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f8125c == null) {
            this.f8125c = new android.util.TypedValue();
        }
        return L.h.h(this.f8123a, resourceId, this.f8125c, i10, eVar);
    }

    public int k(int i9, int i10) {
        return this.f8124b.getInt(i9, i10);
    }

    public int l(int i9, int i10) {
        return this.f8124b.getInteger(i9, i10);
    }

    public int m(int i9, int i10) {
        return this.f8124b.getLayoutDimension(i9, i10);
    }

    public int n(int i9, int i10) {
        return this.f8124b.getResourceId(i9, i10);
    }

    public java.lang.String o(int i9) {
        return this.f8124b.getString(i9);
    }

    public java.lang.CharSequence p(int i9) {
        return this.f8124b.getText(i9);
    }

    public java.lang.CharSequence[] q(int i9) {
        return this.f8124b.getTextArray(i9);
    }

    public android.content.res.TypedArray r() {
        return this.f8124b;
    }

    public boolean s(int i9) {
        return this.f8124b.hasValue(i9);
    }

    public android.util.TypedValue w(int i9) {
        return this.f8124b.peekValue(i9);
    }

    public void x() {
        this.f8124b.recycle();
    }
}
