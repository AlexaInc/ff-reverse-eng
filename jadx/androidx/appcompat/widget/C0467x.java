package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.annotation.NonNull;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: androidx.appcompat.widget.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0467x {

    /* renamed from: l, reason: collision with root package name */
    private static final RectF f5317l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f5318m = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private int f5319a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5320b = false;

    /* renamed from: c, reason: collision with root package name */
    private float f5321c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f5322d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    private float f5323e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    private int[] f5324f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    private boolean f5325g = false;

    /* renamed from: h, reason: collision with root package name */
    private TextPaint f5326h;

    /* renamed from: i, reason: collision with root package name */
    private final TextView f5327i;

    /* renamed from: j, reason: collision with root package name */
    private final Context f5328j;

    /* renamed from: k, reason: collision with root package name */
    private final d f5329k;

    /* renamed from: androidx.appcompat.widget.x$a */
    private static final class a {
        @NonNull
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i5, int i6, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull d dVar) {
            StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i5);
            StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i6 == -1) {
                i6 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i6);
            try {
                dVar.a(obtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return obtain.build();
        }
    }

    /* renamed from: androidx.appcompat.widget.x$b */
    private static class b extends d {
        b() {
        }

        @Override // androidx.appcompat.widget.C0467x.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C0467x.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* renamed from: androidx.appcompat.widget.x$c */
    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.C0467x.b, androidx.appcompat.widget.C0467x.d
        void a(StaticLayout.Builder builder, TextView textView) {
            TextDirectionHeuristic textDirectionHeuristic;
            textDirectionHeuristic = textView.getTextDirectionHeuristic();
            builder.setTextDirection(textDirectionHeuristic);
        }

        @Override // androidx.appcompat.widget.C0467x.d
        boolean b(TextView textView) {
            boolean isHorizontallyScrollable;
            isHorizontallyScrollable = textView.isHorizontallyScrollable();
            return isHorizontallyScrollable;
        }
    }

    /* renamed from: androidx.appcompat.widget.x$d */
    private static class d {
        d() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
        }

        boolean b(TextView textView) {
            return ((Boolean) C0467x.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    C0467x(TextView textView) {
        this.f5327i = textView;
        this.f5328j = textView.getContext();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            this.f5329k = new c();
        } else if (i5 >= 23) {
            this.f5329k = new b();
        } else {
            this.f5329k = new d();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i5 : iArr) {
                if (i5 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i5)) < 0) {
                    arrayList.add(Integer.valueOf(i5));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i6 = 0; i6 < size; i6++) {
                    iArr2[i6] = ((Integer) arrayList.get(i6)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f5319a = 0;
        this.f5322d = -1.0f;
        this.f5323e = -1.0f;
        this.f5321c = -1.0f;
        this.f5324f = new int[0];
        this.f5320b = false;
    }

    private int e(RectF rectF) {
        int length = this.f5324f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i5 = 1;
        int i6 = length - 1;
        int i7 = 0;
        while (i5 <= i6) {
            int i8 = (i5 + i6) / 2;
            if (x(this.f5324f[i8], rectF)) {
                int i9 = i8 + 1;
                i7 = i5;
                i5 = i9;
            } else {
                i7 = i8 - 1;
                i6 = i7;
            }
        }
        return this.f5324f[i7];
    }

    private static Method k(String str) {
        try {
            Method method = (Method) f5318m.get(str);
            if (method != null || (method = TextView.class.getDeclaredMethod(str, null)) == null) {
                return method;
            }
            method.setAccessible(true);
            f5318m.put(str, method);
            return method;
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e5);
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, null);
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e5);
            return obj2;
        }
    }

    private void s(float f5) {
        if (f5 != this.f5327i.getPaint().getTextSize()) {
            this.f5327i.getPaint().setTextSize(f5);
            boolean isInLayout = this.f5327i.isInLayout();
            if (this.f5327i.getLayout() != null) {
                this.f5320b = false;
                try {
                    Method k5 = k("nullLayouts");
                    if (k5 != null) {
                        k5.invoke(this.f5327i, null);
                    }
                } catch (Exception e5) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e5);
                }
                if (isInLayout) {
                    this.f5327i.forceLayout();
                } else {
                    this.f5327i.requestLayout();
                }
                this.f5327i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f5319a == 1) {
            if (!this.f5325g || this.f5324f.length == 0) {
                int floor = ((int) Math.floor((this.f5323e - this.f5322d) / this.f5321c)) + 1;
                int[] iArr = new int[floor];
                for (int i5 = 0; i5 < floor; i5++) {
                    iArr[i5] = Math.round(this.f5322d + (i5 * this.f5321c));
                }
                this.f5324f = b(iArr);
            }
            this.f5320b = true;
        } else {
            this.f5320b = false;
        }
        return this.f5320b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = typedArray.getDimensionPixelSize(i5, -1);
            }
            this.f5324f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z5 = this.f5324f.length > 0;
        this.f5325g = z5;
        if (z5) {
            this.f5319a = 1;
            this.f5322d = r0[0];
            this.f5323e = r0[r1 - 1];
            this.f5321c = -1.0f;
        }
        return z5;
    }

    private boolean x(int i5, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f5327i.getText();
        TransformationMethod transformationMethod = this.f5327i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f5327i)) != null) {
            text = transformation;
        }
        int maxLines = this.f5327i.getMaxLines();
        l(i5);
        StaticLayout d5 = d(text, (Layout.Alignment) m(this.f5327i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (d5.getLineCount() <= maxLines && d5.getLineEnd(d5.getLineCount() - 1) == text.length())) && ((float) d5.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f5327i instanceof C0453i);
    }

    private void z(float f5, float f6, float f7) {
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f5 + "px) is less or equal to (0px)");
        }
        if (f6 <= f5) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f6 + "px) is less or equal to minimum auto-size text size (" + f5 + "px)");
        }
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f7 + "px) is less or equal to (0px)");
        }
        this.f5319a = 1;
        this.f5322d = f5;
        this.f5323e = f6;
        this.f5321c = f7;
        this.f5325g = false;
    }

    void a() {
        if (n()) {
            if (this.f5320b) {
                if (this.f5327i.getMeasuredHeight() <= 0 || this.f5327i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f5329k.b(this.f5327i) ? 1048576 : (this.f5327i.getMeasuredWidth() - this.f5327i.getTotalPaddingLeft()) - this.f5327i.getTotalPaddingRight();
                int height = (this.f5327i.getHeight() - this.f5327i.getCompoundPaddingBottom()) - this.f5327i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f5317l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float e5 = e(rectF);
                        if (e5 != this.f5327i.getTextSize()) {
                            t(0, e5);
                        }
                    } finally {
                    }
                }
            }
            this.f5320b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i5, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(charSequence, alignment, i5, i6, this.f5327i, this.f5326h, this.f5329k);
        }
        return new StaticLayout(charSequence, this.f5326h, i5, alignment, this.f5327i.getLineSpacingMultiplier(), this.f5327i.getLineSpacingExtra(), this.f5327i.getIncludeFontPadding());
    }

    int f() {
        return Math.round(this.f5323e);
    }

    int g() {
        return Math.round(this.f5322d);
    }

    int h() {
        return Math.round(this.f5321c);
    }

    int[] i() {
        return this.f5324f;
    }

    int j() {
        return this.f5319a;
    }

    void l(int i5) {
        TextPaint textPaint = this.f5326h;
        if (textPaint == null) {
            this.f5326h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f5326h.set(this.f5327i.getPaint());
        this.f5326h.setTextSize(i5);
    }

    boolean n() {
        return y() && this.f5319a != 0;
    }

    void o(AttributeSet attributeSet, int i5) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f5328j.obtainStyledAttributes(attributeSet, n.j.f22246g0, i5, 0);
        TextView textView = this.f5327i;
        W.X.m0(textView, textView.getContext(), n.j.f22246g0, attributeSet, obtainStyledAttributes, i5, 0);
        if (obtainStyledAttributes.hasValue(n.j.f22271l0)) {
            this.f5319a = obtainStyledAttributes.getInt(n.j.f22271l0, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(n.j.f22266k0) ? obtainStyledAttributes.getDimension(n.j.f22266k0, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes.hasValue(n.j.f22256i0) ? obtainStyledAttributes.getDimension(n.j.f22256i0, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes.hasValue(n.j.f22251h0) ? obtainStyledAttributes.getDimension(n.j.f22251h0, -1.0f) : -1.0f;
        if (obtainStyledAttributes.hasValue(n.j.f22261j0) && (resourceId = obtainStyledAttributes.getResourceId(n.j.f22261j0, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!y()) {
            this.f5319a = 0;
            return;
        }
        if (this.f5319a == 1) {
            if (!this.f5325g) {
                DisplayMetrics displayMetrics = this.f5328j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i5, int i6, int i7, int i8) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f5328j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i8, i5, displayMetrics), TypedValue.applyDimension(i8, i6, displayMetrics), TypedValue.applyDimension(i8, i7, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i5) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i5 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f5328j.getResources().getDisplayMetrics();
                    for (int i6 = 0; i6 < length; i6++) {
                        iArr2[i6] = Math.round(TypedValue.applyDimension(i5, iArr[i6], displayMetrics));
                    }
                }
                this.f5324f = b(iArr2);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f5325g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i5) {
        if (y()) {
            if (i5 == 0) {
                c();
                return;
            }
            if (i5 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i5);
            }
            DisplayMetrics displayMetrics = this.f5328j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i5, float f5) {
        Context context = this.f5328j;
        s(TypedValue.applyDimension(i5, f5, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
