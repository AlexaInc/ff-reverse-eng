package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ java.lang.String a(java.lang.CharSequence charSequence, java.lang.CharSequence[] charSequenceArr) {
        if (charSequence == null) {
            throw new java.lang.NullPointerException("delimiter");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (charSequenceArr.length > 0) {
            sb.append(charSequenceArr[0]);
            for (int i9 = 1; i9 < charSequenceArr.length; i9++) {
                sb.append(charSequence);
                sb.append(charSequenceArr[i9]);
            }
        }
        return sb.toString();
    }
}
