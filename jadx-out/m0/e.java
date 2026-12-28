package m0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class e implements android.text.method.KeyListener {

    /* renamed from: a, reason: collision with root package name */
    private final android.text.method.KeyListener f28769a;

    /* renamed from: b, reason: collision with root package name */
    private final m0.e.a f28770b;

    public static class a {
        public boolean a(android.text.Editable editable, int i9, android.view.KeyEvent keyEvent) {
            return androidx.emoji2.text.f.g(editable, i9, keyEvent);
        }
    }

    e(android.text.method.KeyListener keyListener) {
        this(keyListener, new m0.e.a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(android.view.View view, android.text.Editable editable, int i9) {
        this.f28769a.clearMetaKeyState(view, editable, i9);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f28769a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(android.view.View view, android.text.Editable editable, int i9, android.view.KeyEvent keyEvent) {
        return this.f28770b.a(editable, i9, keyEvent) || this.f28769a.onKeyDown(view, editable, i9, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(android.view.View view, android.text.Editable editable, android.view.KeyEvent keyEvent) {
        return this.f28769a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(android.view.View view, android.text.Editable editable, int i9, android.view.KeyEvent keyEvent) {
        return this.f28769a.onKeyUp(view, editable, i9, keyEvent);
    }

    e(android.text.method.KeyListener keyListener, m0.e.a aVar) {
        this.f28769a = keyListener;
        this.f28770b = aVar;
    }
}
