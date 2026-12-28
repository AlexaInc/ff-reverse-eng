package m0;

/* renamed from: m0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2927a {

    /* renamed from: a, reason: collision with root package name */
    private final m0.C2927a.b f28755a;

    /* renamed from: b, reason: collision with root package name */
    private int f28756b = com.google.protobuf.Reader.READ_DONE;

    /* renamed from: c, reason: collision with root package name */
    private int f28757c = 0;

    /* renamed from: m0.a$a, reason: collision with other inner class name */
    private static class C0352a extends m0.C2927a.b {

        /* renamed from: a, reason: collision with root package name */
        private final android.widget.EditText f28758a;

        /* renamed from: b, reason: collision with root package name */
        private final m0.g f28759b;

        C0352a(android.widget.EditText editText, boolean z9) {
            this.f28758a = editText;
            m0.g gVar = new m0.g(editText, z9);
            this.f28759b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(m0.b.getInstance());
        }

        @Override // m0.C2927a.b
        android.text.method.KeyListener a(android.text.method.KeyListener keyListener) {
            if (keyListener instanceof m0.e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof android.text.method.NumberKeyListener ? keyListener : new m0.e(keyListener);
        }

        @Override // m0.C2927a.b
        android.view.inputmethod.InputConnection b(android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo) {
            return inputConnection instanceof m0.c ? inputConnection : new m0.c(this.f28758a, inputConnection, editorInfo);
        }

        @Override // m0.C2927a.b
        void c(boolean z9) {
            this.f28759b.c(z9);
        }
    }

    /* renamed from: m0.a$b */
    static class b {
        b() {
        }

        abstract android.text.method.KeyListener a(android.text.method.KeyListener keyListener);

        abstract android.view.inputmethod.InputConnection b(android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo);

        abstract void c(boolean z9);
    }

    public C2927a(android.widget.EditText editText, boolean z9) {
        V.g.h(editText, "editText cannot be null");
        this.f28755a = new m0.C2927a.C0352a(editText, z9);
    }

    public android.text.method.KeyListener a(android.text.method.KeyListener keyListener) {
        return this.f28755a.a(keyListener);
    }

    public android.view.inputmethod.InputConnection b(android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f28755a.b(inputConnection, editorInfo);
    }

    public void c(boolean z9) {
        this.f28755a.c(z9);
    }
}
