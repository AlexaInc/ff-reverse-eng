package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ String a(CharSequence charSequence, CharSequence[] charSequenceArr) {
        if (charSequence == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb = new StringBuilder();
        if (charSequenceArr.length > 0) {
            sb.append(charSequenceArr[0]);
            for (int i5 = 1; i5 < charSequenceArr.length; i5++) {
                sb.append(charSequence);
                sb.append(charSequenceArr[i5]);
            }
        }
        return sb.toString();
    }
}
