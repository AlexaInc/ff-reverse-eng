package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class h {
    public static /* synthetic */ void a(android.widget.EditText[] editTextArr, android.view.View view, boolean z9) {
        for (android.widget.EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        com.google.android.material.internal.v.g(view, false);
    }

    public static void c(final android.widget.EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        android.view.View.OnFocusChangeListener onFocusChangeListener = new android.view.View.OnFocusChangeListener() { // from class: com.google.android.material.datepicker.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(android.view.View view, boolean z9) {
                com.google.android.material.datepicker.h.a(editTextArr, view, z9);
            }
        };
        for (android.widget.EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        final android.widget.EditText editText2 = editTextArr[0];
        editText2.postDelayed(new java.lang.Runnable() { // from class: com.google.android.material.datepicker.g
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.material.internal.v.k(editText2, false);
            }
        }, 100L);
    }
}
