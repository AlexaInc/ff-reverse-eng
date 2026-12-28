package com.google.android.material.textfield;

import X.AbstractC0403c;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class t {

    /* renamed from: a, reason: collision with root package name */
    final TextInputLayout f18000a;

    /* renamed from: b, reason: collision with root package name */
    final s f18001b;

    /* renamed from: c, reason: collision with root package name */
    final Context f18002c;

    /* renamed from: d, reason: collision with root package name */
    final CheckableImageButton f18003d;

    t(s sVar) {
        this.f18000a = sVar.f17974a;
        this.f18001b = sVar;
        this.f18002c = sVar.getContext();
        this.f18003d = sVar.r();
    }

    void a(Editable editable) {
    }

    void b(CharSequence charSequence, int i5, int i6, int i7) {
    }

    int c() {
        return 0;
    }

    int d() {
        return 0;
    }

    View.OnFocusChangeListener e() {
        return null;
    }

    View.OnClickListener f() {
        return null;
    }

    View.OnFocusChangeListener g() {
        return null;
    }

    AbstractC0403c.a h() {
        return null;
    }

    boolean i(int i5) {
        return true;
    }

    boolean j() {
        return false;
    }

    boolean k() {
        return false;
    }

    boolean l() {
        return false;
    }

    boolean m() {
        return false;
    }

    void n(EditText editText) {
    }

    void p(View view, AccessibilityEvent accessibilityEvent) {
    }

    void q(boolean z5) {
    }

    final void r() {
        this.f18001b.L(false);
    }

    void s() {
    }

    boolean t() {
        return false;
    }

    void u() {
    }

    void o(View view, X.I i5) {
    }
}
