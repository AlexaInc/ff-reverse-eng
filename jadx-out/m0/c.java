package m0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class c extends android.view.inputmethod.InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.TextView f28763a;

    /* renamed from: b, reason: collision with root package name */
    private final m0.c.a f28764b;

    public static class a {
        public boolean a(android.view.inputmethod.InputConnection inputConnection, android.text.Editable editable, int i9, int i10, boolean z9) {
            return androidx.emoji2.text.f.f(inputConnection, editable, i9, i10, z9);
        }

        public void b(android.view.inputmethod.EditorInfo editorInfo) {
            if (androidx.emoji2.text.f.i()) {
                androidx.emoji2.text.f.c().v(editorInfo);
            }
        }
    }

    c(android.widget.TextView textView, android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new m0.c.a());
    }

    private android.text.Editable a() {
        return this.f28763a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i9, int i10) {
        return this.f28764b.a(this, a(), i9, i10, false) || super.deleteSurroundingText(i9, i10);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i9, int i10) {
        return this.f28764b.a(this, a(), i9, i10, true) || super.deleteSurroundingTextInCodePoints(i9, i10);
    }

    c(android.widget.TextView textView, android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo, m0.c.a aVar) {
        super(inputConnection, false);
        this.f28763a = textView;
        this.f28764b = aVar;
        aVar.b(editorInfo);
    }
}
