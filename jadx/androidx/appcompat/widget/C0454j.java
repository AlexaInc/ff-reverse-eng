package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import m0.C2165a;

/* renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0454j {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f5286a;

    /* renamed from: b, reason: collision with root package name */
    private final C2165a f5287b;

    C0454j(EditText editText) {
        this.f5286a = editText;
        this.f5287b = new C2165a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f5287b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void c(AttributeSet attributeSet, int i5) {
        TypedArray obtainStyledAttributes = this.f5286a.getContext().obtainStyledAttributes(attributeSet, n.j.f22246g0, i5, 0);
        try {
            boolean z5 = obtainStyledAttributes.hasValue(n.j.f22316u0) ? obtainStyledAttributes.getBoolean(n.j.f22316u0, true) : true;
            obtainStyledAttributes.recycle();
            e(z5);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f5287b.b(inputConnection, editorInfo);
    }

    void e(boolean z5) {
        this.f5287b.c(z5);
    }
}
