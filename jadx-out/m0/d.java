package m0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class d implements android.text.InputFilter {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.TextView f28765a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.emoji2.text.f.AbstractC0167f f28766b;

    private static class a extends androidx.emoji2.text.f.AbstractC0167f {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.ref.Reference f28767a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.ref.Reference f28768b;

        a(android.widget.TextView textView, m0.d dVar) {
            this.f28767a = new java.lang.ref.WeakReference(textView);
            this.f28768b = new java.lang.ref.WeakReference(dVar);
        }

        private boolean c(android.widget.TextView textView, android.text.InputFilter inputFilter) {
            android.text.InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (android.text.InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.f.AbstractC0167f
        public void b() {
            java.lang.CharSequence text;
            java.lang.CharSequence p9;
            super.b();
            android.widget.TextView textView = (android.widget.TextView) this.f28767a.get();
            if (c(textView, (android.text.InputFilter) this.f28768b.get()) && textView.isAttachedToWindow() && text != (p9 = androidx.emoji2.text.f.c().p((text = textView.getText())))) {
                int selectionStart = android.text.Selection.getSelectionStart(p9);
                int selectionEnd = android.text.Selection.getSelectionEnd(p9);
                textView.setText(p9);
                if (p9 instanceof android.text.Spannable) {
                    m0.d.b((android.text.Spannable) p9, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(android.widget.TextView textView) {
        this.f28765a = textView;
    }

    private androidx.emoji2.text.f.AbstractC0167f a() {
        if (this.f28766b == null) {
            this.f28766b = new m0.d.a(this.f28765a, this);
        }
        return this.f28766b;
    }

    static void b(android.text.Spannable spannable, int i9, int i10) {
        if (i9 >= 0 && i10 >= 0) {
            android.text.Selection.setSelection(spannable, i9, i10);
        } else if (i9 >= 0) {
            android.text.Selection.setSelection(spannable, i9);
        } else if (i10 >= 0) {
            android.text.Selection.setSelection(spannable, i10);
        }
    }

    @Override // android.text.InputFilter
    public java.lang.CharSequence filter(java.lang.CharSequence charSequence, int i9, int i10, android.text.Spanned spanned, int i11, int i12) {
        if (this.f28765a.isInEditMode()) {
            return charSequence;
        }
        int e9 = androidx.emoji2.text.f.c().e();
        if (e9 != 0) {
            if (e9 == 1) {
                if (i12 == 0 && i11 == 0 && spanned.length() == 0 && charSequence == this.f28765a.getText()) {
                    return charSequence;
                }
                if (charSequence == null) {
                    return charSequence;
                }
                if (i9 != 0 || i10 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i9, i10);
                }
                return androidx.emoji2.text.f.c().q(charSequence, 0, charSequence.length());
            }
            if (e9 != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.f.c().t(a());
        return charSequence;
    }
}
