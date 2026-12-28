package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0792j {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.EditText f8229a;

    /* renamed from: b, reason: collision with root package name */
    private final m0.C2927a f8230b;

    C0792j(android.widget.EditText editText) {
        this.f8229a = editText;
        this.f8230b = new m0.C2927a(editText, false);
    }

    android.text.method.KeyListener a(android.text.method.KeyListener keyListener) {
        return b(keyListener) ? this.f8230b.a(keyListener) : keyListener;
    }

    boolean b(android.text.method.KeyListener keyListener) {
        return !(keyListener instanceof android.text.method.NumberKeyListener);
    }

    void c(android.util.AttributeSet attributeSet, int i9) {
        android.content.res.TypedArray obtainStyledAttributes = this.f8229a.getContext().obtainStyledAttributes(attributeSet, n.j.f29254g0, i9, 0);
        try {
            boolean z9 = obtainStyledAttributes.hasValue(n.j.f29324u0) ? obtainStyledAttributes.getBoolean(n.j.f29324u0, true) : true;
            obtainStyledAttributes.recycle();
            e(z9);
        } catch (java.lang.Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    android.view.inputmethod.InputConnection d(android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo) {
        return this.f8230b.b(inputConnection, editorInfo);
    }

    void e(boolean z9) {
        this.f8230b.c(z9);
    }
}
