package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class AppCompatEmojiTextHelper {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.TextView f7708a;

    /* renamed from: b, reason: collision with root package name */
    private final m0.f f7709b;

    AppCompatEmojiTextHelper(android.widget.TextView textView) {
        this.f7708a = textView;
        this.f7709b = new m0.f(textView, false);
    }

    android.text.InputFilter[] a(android.text.InputFilter[] inputFilterArr) {
        return this.f7709b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f7709b.b();
    }

    void c(android.util.AttributeSet attributeSet, int i9) {
        android.content.res.TypedArray obtainStyledAttributes = this.f7708a.getContext().obtainStyledAttributes(attributeSet, n.j.f29254g0, i9, 0);
        try {
            boolean z9 = obtainStyledAttributes.hasValue(n.j.f29324u0) ? obtainStyledAttributes.getBoolean(n.j.f29324u0, true) : true;
            obtainStyledAttributes.recycle();
            e(z9);
        } catch (java.lang.Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z9) {
        this.f7709b.c(z9);
    }

    void e(boolean z9) {
        this.f7709b.d(z9);
    }

    public android.text.method.TransformationMethod f(android.text.method.TransformationMethod transformationMethod) {
        return this.f7709b.e(transformationMethod);
    }
}
