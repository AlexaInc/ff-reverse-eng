package Z;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String[] f5871a = new java.lang.String[0];

    private static class a {
        static void a(android.view.inputmethod.EditorInfo editorInfo, java.lang.CharSequence charSequence, int i9) {
            editorInfo.setInitialSurroundingSubText(charSequence, i9);
        }
    }

    public static java.lang.String[] a(android.view.inputmethod.EditorInfo editorInfo) {
        java.lang.String[] strArr;
        if (android.os.Build.VERSION.SDK_INT >= 25) {
            strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f5871a;
        }
        android.os.Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return f5871a;
        }
        java.lang.String[] stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (stringArray == null) {
            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        }
        return stringArray != null ? stringArray : f5871a;
    }

    private static boolean b(java.lang.CharSequence charSequence, int i9, int i10) {
        if (i10 == 0) {
            return java.lang.Character.isLowSurrogate(charSequence.charAt(i9));
        }
        if (i10 != 1) {
            return false;
        }
        return java.lang.Character.isHighSurrogate(charSequence.charAt(i9));
    }

    private static boolean c(int i9) {
        int i10 = i9 & 4095;
        return i10 == 129 || i10 == 225 || i10 == 18;
    }

    public static void d(android.view.inputmethod.EditorInfo editorInfo, java.lang.String[] strArr) {
        if (android.os.Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new android.os.Bundle();
        }
        editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
        editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
    }

    public static void e(android.view.inputmethod.EditorInfo editorInfo, java.lang.CharSequence charSequence, int i9) {
        V.g.g(charSequence);
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            Z.c.a.a(editorInfo, charSequence, i9);
            return;
        }
        int i10 = editorInfo.initialSelStart;
        int i11 = editorInfo.initialSelEnd;
        int i12 = i10 > i11 ? i11 - i9 : i10 - i9;
        int i13 = i10 > i11 ? i10 - i9 : i11 - i9;
        int length = charSequence.length();
        if (i9 < 0 || i12 < 0 || i13 > length) {
            g(editorInfo, null, 0, 0);
            return;
        }
        if (c(editorInfo.inputType)) {
            g(editorInfo, null, 0, 0);
        } else if (length <= 2048) {
            g(editorInfo, charSequence, i12, i13);
        } else {
            h(editorInfo, charSequence, i12, i13);
        }
    }

    public static void f(android.view.inputmethod.EditorInfo editorInfo, java.lang.CharSequence charSequence) {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            Z.c.a.a(editorInfo, charSequence, 0);
        } else {
            e(editorInfo, charSequence, 0);
        }
    }

    private static void g(android.view.inputmethod.EditorInfo editorInfo, java.lang.CharSequence charSequence, int i9, int i10) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new android.os.Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new android.text.SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i9);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i10);
    }

    private static void h(android.view.inputmethod.EditorInfo editorInfo, java.lang.CharSequence charSequence, int i9, int i10) {
        int i11 = i10 - i9;
        int i12 = i11 > 1024 ? 0 : i11;
        int i13 = 2048 - i12;
        int min = java.lang.Math.min(charSequence.length() - i10, i13 - java.lang.Math.min(i9, (int) (i13 * 0.8d)));
        int min2 = java.lang.Math.min(i9, i13 - min);
        int i14 = i9 - min2;
        if (b(charSequence, i14, 0)) {
            i14++;
            min2--;
        }
        if (b(charSequence, (i10 + min) - 1, 1)) {
            min--;
        }
        g(editorInfo, i12 != i11 ? android.text.TextUtils.concat(charSequence.subSequence(i14, i14 + min2), charSequence.subSequence(i10, min + i10)) : charSequence.subSequence(i14, min2 + i12 + min + i14), min2, i12 + min2);
    }
}
