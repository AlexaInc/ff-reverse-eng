package androidx.appcompat.widget;

import L.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import o.AbstractC2242a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class W {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5180a;

    /* renamed from: b, reason: collision with root package name */
    private final TypedArray f5181b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f5182c;

    private W(Context context, TypedArray typedArray) {
        this.f5180a = context;
        this.f5181b = typedArray;
    }

    public static W t(Context context, int i5, int[] iArr) {
        return new W(context, context.obtainStyledAttributes(i5, iArr));
    }

    public static W u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new W(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static W v(Context context, AttributeSet attributeSet, int[] iArr, int i5, int i6) {
        return new W(context, context.obtainStyledAttributes(attributeSet, iArr, i5, i6));
    }

    public boolean a(int i5, boolean z5) {
        return this.f5181b.getBoolean(i5, z5);
    }

    public int b(int i5, int i6) {
        return this.f5181b.getColor(i5, i6);
    }

    public ColorStateList c(int i5) {
        int resourceId;
        ColorStateList a5;
        return (!this.f5181b.hasValue(i5) || (resourceId = this.f5181b.getResourceId(i5, 0)) == 0 || (a5 = AbstractC2242a.a(this.f5180a, resourceId)) == null) ? this.f5181b.getColorStateList(i5) : a5;
    }

    public float d(int i5, float f5) {
        return this.f5181b.getDimension(i5, f5);
    }

    public int e(int i5, int i6) {
        return this.f5181b.getDimensionPixelOffset(i5, i6);
    }

    public int f(int i5, int i6) {
        return this.f5181b.getDimensionPixelSize(i5, i6);
    }

    public Drawable g(int i5) {
        int resourceId;
        return (!this.f5181b.hasValue(i5) || (resourceId = this.f5181b.getResourceId(i5, 0)) == 0) ? this.f5181b.getDrawable(i5) : AbstractC2242a.b(this.f5180a, resourceId);
    }

    public Drawable h(int i5) {
        int resourceId;
        if (!this.f5181b.hasValue(i5) || (resourceId = this.f5181b.getResourceId(i5, 0)) == 0) {
            return null;
        }
        return C0452h.b().d(this.f5180a, resourceId, true);
    }

    public float i(int i5, float f5) {
        return this.f5181b.getFloat(i5, f5);
    }

    public Typeface j(int i5, int i6, h.e eVar) {
        int resourceId = this.f5181b.getResourceId(i5, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f5182c == null) {
            this.f5182c = new TypedValue();
        }
        return L.h.h(this.f5180a, resourceId, this.f5182c, i6, eVar);
    }

    public int k(int i5, int i6) {
        return this.f5181b.getInt(i5, i6);
    }

    public int l(int i5, int i6) {
        return this.f5181b.getInteger(i5, i6);
    }

    public int m(int i5, int i6) {
        return this.f5181b.getLayoutDimension(i5, i6);
    }

    public int n(int i5, int i6) {
        return this.f5181b.getResourceId(i5, i6);
    }

    public String o(int i5) {
        return this.f5181b.getString(i5);
    }

    public CharSequence p(int i5) {
        return this.f5181b.getText(i5);
    }

    public CharSequence[] q(int i5) {
        return this.f5181b.getTextArray(i5);
    }

    public TypedArray r() {
        return this.f5181b;
    }

    public boolean s(int i5) {
        return this.f5181b.hasValue(i5);
    }

    public TypedValue w(int i5) {
        return this.f5181b.peekValue(i5);
    }

    public void x() {
        this.f5181b.recycle();
    }
}
