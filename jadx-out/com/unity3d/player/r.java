package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class r implements android.text.TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final android.content.Context f22970a;

    /* renamed from: b, reason: collision with root package name */
    public final com.unity3d.player.UnityPlayer f22971b;

    /* renamed from: c, reason: collision with root package name */
    public final android.widget.EditText f22972c = createEditText(this);

    /* renamed from: d, reason: collision with root package name */
    public boolean f22973d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f22974e;

    /* renamed from: f, reason: collision with root package name */
    public com.unity3d.player.a0 f22975f;

    public r(android.content.Context context, com.unity3d.player.UnityPlayer unityPlayer) {
        this.f22970a = context;
        this.f22971b = unityPlayer;
    }

    public void a(java.lang.String str, int i9, boolean z9, boolean z10, boolean z11, boolean z12, java.lang.String str2, int i10, boolean z13, boolean z14) {
        this.f22974e = z14;
        setupTextInput(str, i9, z9, z10, z11, z12, str2, i10);
        a(z13);
    }

    public abstract void a(boolean z9);

    @Override // android.text.TextWatcher
    public final void afterTextChanged(android.text.Editable editable) {
        this.f22971b.reportSoftInputStr(editable.toString(), 0, false);
        int selectionStart = this.f22972c.getSelectionStart();
        this.f22971b.reportSoftInputSelection(selectionStart, this.f22972c.getSelectionEnd() - selectionStart);
    }

    public final java.lang.String b() {
        android.widget.EditText editText = this.f22972c;
        if (editText == null) {
            return null;
        }
        return editText.getText().toString();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
    }

    public abstract void c();

    public abstract android.widget.EditText createEditText(com.unity3d.player.r rVar);

    public boolean d() {
        return this.f22974e;
    }

    public abstract void e();

    public final void f() {
        ((android.view.inputmethod.InputMethodManager) this.f22970a.getSystemService("input_method")).showSoftInput(this.f22972c, 0);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
    }

    public void setupTextInput(java.lang.String str, int i9, boolean z9, boolean z10, boolean z11, boolean z12, java.lang.String str2, int i10) {
        this.f22972c.setOnEditorActionListener(new com.unity3d.player.q(this));
        this.f22972c.setImeOptions(6);
        this.f22972c.setText(str);
        this.f22972c.setHint(str2);
        this.f22972c.setHintTextColor(1627389952);
        android.widget.EditText editText = this.f22972c;
        int i11 = (z9 ? org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS : 524288) | (z10 ? 131072 : 0) | (z11 ? 128 : 0);
        if (i9 >= 0 && i9 <= 11) {
            int i12 = new int[]{1, 16385, 12290, 17, 2, 3, 8289, 33, 1, 16417, 17, 8194}[i9];
            if ((i12 & 2) != 0) {
                i11 = (z11 ? 16 : 0) | i12;
            } else {
                i11 |= i12;
            }
        }
        editText.setInputType(i11);
        this.f22972c.setImeOptions(33554432);
        if (i10 > 0) {
            this.f22972c.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(i10)});
        }
        this.f22972c.addTextChangedListener(this);
        android.widget.EditText editText2 = this.f22972c;
        editText2.setSelection(editText2.getText().length());
        this.f22972c.setClickable(true);
    }

    public final void a(java.lang.String str, boolean z9) {
        this.f22972c.setSelection(0, 0);
        this.f22971b.reportSoftInputStr(str, 1, z9);
    }

    public final java.lang.String a() {
        android.view.inputmethod.InputMethodSubtype currentInputMethodSubtype = ((android.view.inputmethod.InputMethodManager) this.f22970a.getSystemService("input_method")).getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype == null) {
            return null;
        }
        java.lang.String locale = currentInputMethodSubtype.getLocale();
        if (locale != null && !locale.equals("")) {
            return locale;
        }
        return currentInputMethodSubtype.getMode() + " " + currentInputMethodSubtype.getExtraValue();
    }
}
