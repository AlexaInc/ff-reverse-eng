package m0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e implements KeyListener {

    /* renamed from: a, reason: collision with root package name */
    private final KeyListener f21851a;

    /* renamed from: b, reason: collision with root package name */
    private final a f21852b;

    public static class a {
        public boolean a(Editable editable, int i5, KeyEvent keyEvent) {
            return androidx.emoji2.text.f.g(editable, i5, keyEvent);
        }
    }

    e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i5) {
        this.f21851a.clearMetaKeyState(view, editable, i5);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f21851a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i5, KeyEvent keyEvent) {
        return this.f21852b.a(editable, i5, keyEvent) || this.f21851a.onKeyDown(view, editable, i5, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f21851a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i5, KeyEvent keyEvent) {
        return this.f21851a.onKeyUp(view, editable, i5, keyEvent);
    }

    e(KeyListener keyListener, a aVar) {
        this.f21851a = keyListener;
        this.f21852b = aVar;
    }
}
