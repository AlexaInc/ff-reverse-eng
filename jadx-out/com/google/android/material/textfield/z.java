package com.google.android.material.textfield;

/* loaded from: /home/user/ff_apk/classes.dex */
class z extends com.google.android.material.textfield.t {

    /* renamed from: e, reason: collision with root package name */
    private int f21134e;

    /* renamed from: f, reason: collision with root package name */
    private android.widget.EditText f21135f;

    /* renamed from: g, reason: collision with root package name */
    private final android.view.View.OnClickListener f21136g;

    z(com.google.android.material.textfield.s sVar, int i9) {
        super(sVar);
        this.f21134e = w4.AbstractC3368d.f31303a;
        this.f21136g = new android.view.View.OnClickListener() { // from class: com.google.android.material.textfield.y
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.google.android.material.textfield.z.v(com.google.android.material.textfield.z.this, view);
            }
        };
        if (i9 != 0) {
            this.f21134e = i9;
        }
    }

    public static /* synthetic */ void v(com.google.android.material.textfield.z zVar, android.view.View view) {
        android.widget.EditText editText = zVar.f21135f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (zVar.w()) {
            zVar.f21135f.setTransformationMethod(null);
        } else {
            zVar.f21135f.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            zVar.f21135f.setSelection(selectionEnd);
        }
        zVar.r();
    }

    private boolean w() {
        android.widget.EditText editText = this.f21135f;
        return editText != null && (editText.getTransformationMethod() instanceof android.text.method.PasswordTransformationMethod);
    }

    private static boolean x(android.widget.EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.t
    void b(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        r();
    }

    @Override // com.google.android.material.textfield.t
    int c() {
        return w4.h.f31392M;
    }

    @Override // com.google.android.material.textfield.t
    int d() {
        return this.f21134e;
    }

    @Override // com.google.android.material.textfield.t
    android.view.View.OnClickListener f() {
        return this.f21136g;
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
    void n(android.widget.EditText editText) {
        this.f21135f = editText;
        r();
    }

    @Override // com.google.android.material.textfield.t
    void s() {
        if (x(this.f21135f)) {
            this.f21135f.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.t
    void u() {
        android.widget.EditText editText = this.f21135f;
        if (editText != null) {
            editText.setTransformationMethod(android.text.method.PasswordTransformationMethod.getInstance());
        }
    }
}
