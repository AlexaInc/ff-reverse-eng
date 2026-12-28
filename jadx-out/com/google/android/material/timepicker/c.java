package com.google.android.material.timepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
class c implements android.text.InputFilter {

    /* renamed from: a, reason: collision with root package name */
    private int f21199a;

    public c(int i9) {
        this.f21199a = i9;
    }

    @Override // android.text.InputFilter
    public java.lang.CharSequence filter(java.lang.CharSequence charSequence, int i9, int i10, android.text.Spanned spanned, int i11, int i12) {
        try {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(spanned);
            sb.replace(i11, i12, charSequence.subSequence(i9, i10).toString());
            if (java.lang.Integer.parseInt(sb.toString()) <= this.f21199a) {
                return null;
            }
            return "";
        } catch (java.lang.NumberFormatException unused) {
            return "";
        }
    }
}
