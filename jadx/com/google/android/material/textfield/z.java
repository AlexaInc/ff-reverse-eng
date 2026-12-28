package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import w4.AbstractC2446d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class z extends t {

    /* renamed from: e, reason: collision with root package name */
    private int f18051e;

    /* renamed from: f, reason: collision with root package name */
    private EditText f18052f;

    /* renamed from: g, reason: collision with root package name */
    private final View.OnClickListener f18053g;

    z(s sVar, int i5) {
        super(sVar);
        this.f18051e = AbstractC2446d.f23391a;
        this.f18053g = new View.OnClickListener() { // from class: com.google.android.material.textfield.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z.v(z.this, view);
            }
        };
        if (i5 != 0) {
            this.f18051e = i5;
        }
    }

    public static /* synthetic */ void v(z zVar, View view) {
        EditText editText = zVar.f18052f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (zVar.w()) {
            zVar.f18052f.setTransformationMethod(null);
        } else {
            zVar.f18052f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            zVar.f18052f.setSelection(selectionEnd);
        }
        zVar.r();
    }

    private boolean w() {
        EditText editText = this.f18052f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.t
    void b(CharSequence charSequence, int i5, int i6, int i7) {
        r();
    }

    @Override // com.google.android.material.textfield.t
    int c() {
        return w4.h.f23480M;
    }

    @Override // com.google.android.material.textfield.t
    int d() {
        return this.f18051e;
    }

    @Override // com.google.android.material.textfield.t
    View.OnClickListener f() {
        return this.f18053g;
    }

    @Override // com.google.android.material.textfield.t
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.t
    boolean m() {
        return !w();
    }

    @Override // com.google.android.material.textfield.t
    void n(EditText editText) {
        this.f18052f = editText;
        r();
    }

    @Override // com.google.android.material.textfield.t
    void s() {
        if (x(this.f18052f)) {
            this.f18052f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.t
    void u() {
        EditText editText = this.f18052f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
