package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class AppCompatEmojiTextHelper {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f4765a;

    /* renamed from: b, reason: collision with root package name */
    private final m0.f f4766b;

    AppCompatEmojiTextHelper(TextView textView) {
        this.f4765a = textView;
        this.f4766b = new m0.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f4766b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f4766b.b();
    }

    void c(AttributeSet attributeSet, int i5) {
        TypedArray obtainStyledAttributes = this.f4765a.getContext().obtainStyledAttributes(attributeSet, n.j.f22246g0, i5, 0);
        try {
            boolean z5 = obtainStyledAttributes.hasValue(n.j.f22316u0) ? obtainStyledAttributes.getBoolean(n.j.f22316u0, true) : true;
            obtainStyledAttributes.recycle();
            e(z5);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z5) {
        this.f4766b.c(z5);
    }

    void e(boolean z5) {
        this.f4766b.d(z5);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f4766b.e(transformationMethod);
    }
}
