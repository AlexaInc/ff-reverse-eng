package m0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class g implements android.text.TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.EditText f28776a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f28777b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.f.AbstractC0167f f28778c;

    /* renamed from: d, reason: collision with root package name */
    private int f28779d = com.google.protobuf.Reader.READ_DONE;

    /* renamed from: e, reason: collision with root package name */
    private int f28780e = 0;

    /* renamed from: f, reason: collision with root package name */
    private boolean f28781f = true;

    private static class a extends androidx.emoji2.text.f.AbstractC0167f {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.ref.Reference f28782a;

        a(android.widget.EditText editText) {
            this.f28782a = new java.lang.ref.WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.AbstractC0167f
        public void b() {
            super.b();
            m0.g.b((android.widget.EditText) this.f28782a.get(), 1);
        }
    }

    g(android.widget.EditText editText, boolean z9) {
        this.f28776a = editText;
        this.f28777b = z9;
    }

    private androidx.emoji2.text.f.AbstractC0167f a() {
        if (this.f28778c == null) {
            this.f28778c = new m0.g.a(this.f28776a);
        }
        return this.f28778c;
    }

    static void b(android.widget.EditText editText, int i9) {
        if (i9 == 1 && editText != null && editText.isAttachedToWindow()) {
            android.text.Editable editableText = editText.getEditableText();
            int selectionStart = android.text.Selection.getSelectionStart(editableText);
            int selectionEnd = android.text.Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.f.c().p(editableText);
            m0.d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f28781f) {
            return (this.f28777b || androidx.emoji2.text.f.i()) ? false : true;
        }
        return true;
    }

    public void c(boolean z9) {
        if (this.f28781f != z9) {
            if (this.f28778c != null) {
                androidx.emoji2.text.f.c().u(this.f28778c);
            }
            this.f28781f = z9;
            if (z9) {
                b(this.f28776a, androidx.emoji2.text.f.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        if (this.f28776a.isInEditMode() || d() || i10 > i11 || !(charSequence instanceof android.text.Spannable)) {
            return;
        }
        int e9 = androidx.emoji2.text.f.c().e();
        if (e9 != 0) {
            if (e9 == 1) {
                androidx.emoji2.text.f.c().s((android.text.Spannable) charSequence, i9, i9 + i11, this.f28779d, this.f28780e);
                return;
            } else if (e9 != 3) {
                return;
            }
        }
        androidx.emoji2.text.f.c().t(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(android.text.Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
    }
}
